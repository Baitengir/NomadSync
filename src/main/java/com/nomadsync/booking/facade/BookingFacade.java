package com.nomadsync.booking.facade;

import com.nomadsync.booking.domain.Booking;
import com.nomadsync.booking.domain.BookingStatus;
import com.nomadsync.booking.repository.BookingRepository;
import com.nomadsync.host.domain.Host;
import com.nomadsync.host.repository.HostRepository;
import com.nomadsync.inventory.domain.Inventory;
import com.nomadsync.inventory.repository.InventoryRepository;
import com.nomadsync.notification.port.NotificationPort;
import com.nomadsync.payment.port.PaymentPort;
import com.nomadsync.tax.port.TaxPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookingFacade {

    private final BookingRepository bookingRepository;
    private final InventoryRepository inventoryRepository;
    private final HostRepository hostRepository;
    private final NotificationPort notificationPort;
    private final PaymentPort paymentPort;
    private final TaxPort taxPort;

    @Transactional
    public Booking createBooking(Long inventoryId, String operatorName, LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null || !endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("Invalid dates: endDate must be after startDate");
        }
        Inventory inventory = inventoryRepository.findById(inventoryId)
                .orElseThrow(() -> new IllegalArgumentException("Inventory not found: " + inventoryId));

        long nights = ChronoUnit.DAYS.between(startDate, endDate);
        BigDecimal total = inventory.getPricePerNight().multiply(BigDecimal.valueOf(nights));

        Booking booking = Booking.builder()
                .inventoryId(inventory.getId())
                .operatorName(operatorName)
                .startDate(startDate)
                .endDate(endDate)
                .status(BookingStatus.PENDING)
                .totalPrice(total)
                .build();

        booking = bookingRepository.save(booking);

        Host host = hostRepository.findById(inventory.getHostId())
                .orElseThrow(() -> new IllegalStateException("Host not found for inventory hostId=" + inventory.getHostId()));

        // Strategy: send notification via configured channel (Telegram for now)
        notificationPort.sendBookingRequest(booking, host);

        return booking;
    }

    @Transactional(readOnly = true)
    public Booking getBooking(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingId));
    }

    @Transactional
    public Booking confirmBooking(Long bookingId) {
        Booking booking = getBooking(bookingId);
        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }

    @Transactional
    public Booking rejectBooking(Long bookingId) {
        Booking booking = getBooking(bookingId);
        booking.setStatus(BookingStatus.REJECTED);
        return bookingRepository.save(booking);
    }

    @Transactional
    public Booking processPaymentAndFiscalize(Long bookingId) {
        Booking booking = getBooking(bookingId);
        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            log.warn("Attempt to pay for non-confirmed booking {} with status {}", bookingId, booking.getStatus());
        }
        boolean paid = paymentPort.processPayment(booking.getId(), booking.getTotalPrice());
        if (!paid) {
            throw new IllegalStateException("Payment failed for booking " + bookingId);
        }
        String fiscalId = taxPort.registerFiscalReceipt(booking.getId(), booking.getTotalPrice());
        log.info("Booking {} fiscalized with fiscalId {}", bookingId, fiscalId);
        booking.setStatus(BookingStatus.PAID);
        return bookingRepository.save(booking);
    }

    @Transactional(readOnly = true)
    public String generatePaymentLink(Long bookingId) {
        Booking booking = getBooking(bookingId);
        return paymentPort.generatePaymentLink(booking.getId(), booking.getTotalPrice());
    }
}
