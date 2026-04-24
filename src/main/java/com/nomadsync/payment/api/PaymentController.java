package com.nomadsync.payment.api;

import com.nomadsync.booking.api.BookingDtos;
import com.nomadsync.booking.domain.Booking;
import com.nomadsync.booking.facade.BookingFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final BookingFacade bookingFacade;

    // Simulates frontend payment success and triggers TaxPort
    @PostMapping("/{bookingId}/pay")
    public ResponseEntity<BookingDtos.BookingResponse> pay(@PathVariable Long bookingId) {
        Booking booking = bookingFacade.processPaymentAndFiscalize(bookingId);
        return ResponseEntity.ok(BookingDtos.BookingResponse.from(booking));
    }
}
