package com.nomadsync.booking.api;

import com.nomadsync.booking.domain.Booking;
import com.nomadsync.booking.facade.BookingFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.nomadsync.booking.api.BookingDtos.*;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingFacade bookingFacade;

    @PostMapping
    public ResponseEntity<BookingResponse> create(@RequestBody CreateBookingRequest req) {
        Booking booking = bookingFacade.createBooking(req.getInventoryId(), req.getOperatorName(), req.getStartDate(), req.getEndDate());
        String paymentLink = bookingFacade.generatePaymentLink(booking.getId());
        BookingResponse resp = BookingResponse.from(booking);
        resp.setPaymentLink(paymentLink);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getById(@PathVariable Long id) {
        Booking booking = bookingFacade.getBooking(id);
        return ResponseEntity.ok(BookingResponse.from(booking));
    }
}
