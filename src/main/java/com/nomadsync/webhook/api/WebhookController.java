package com.nomadsync.webhook.api;

import com.nomadsync.booking.api.BookingDtos;
import com.nomadsync.booking.domain.Booking;
import com.nomadsync.booking.facade.BookingFacade;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/telegram")
@RequiredArgsConstructor
public class WebhookController {

    private final BookingFacade bookingFacade;

    @Data
    public static class TelegramWebhookPayload {
        private Long bookingId;
        private String action; // e.g., CONFIRM or REJECT (MVP: only CONFIRM used)
    }

    @PostMapping
    public ResponseEntity<BookingDtos.BookingResponse> handle(@RequestBody TelegramWebhookPayload payload) {
        if (payload.getBookingId() == null) {
            return ResponseEntity.badRequest().build();
        }
        Booking booking;
        if ("REJECT".equalsIgnoreCase(payload.getAction())) {
            booking = bookingFacade.rejectBooking(payload.getBookingId());
        } else {
            booking = bookingFacade.confirmBooking(payload.getBookingId());
        }
        return ResponseEntity.ok(BookingDtos.BookingResponse.from(booking));
    }
}
