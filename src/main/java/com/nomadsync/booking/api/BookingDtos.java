package com.nomadsync.booking.api;

import com.nomadsync.booking.domain.Booking;
import com.nomadsync.booking.domain.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BookingDtos {

    @Data
    public static class CreateBookingRequest {
        private Long inventoryId;
        private String operatorName;
        private LocalDate startDate;
        private LocalDate endDate;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class BookingResponse {
        private Long id;
        private Long inventoryId;
        private String operatorName;
        private LocalDate startDate;
        private LocalDate endDate;
        private BookingStatus status;
        private BigDecimal totalPrice;
        private String paymentLink; // optional

        public static BookingResponse from(Booking b) {
            return BookingResponse.builder()
                    .id(b.getId())
                    .inventoryId(b.getInventoryId())
                    .operatorName(b.getOperatorName())
                    .startDate(b.getStartDate())
                    .endDate(b.getEndDate())
                    .status(b.getStatus())
                    .totalPrice(b.getTotalPrice())
                    .build();
        }
    }
}
