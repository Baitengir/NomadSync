package com.nomadsync.payment.port;

import java.math.BigDecimal;

public interface PaymentPort {
    String generatePaymentLink(Long bookingId, BigDecimal amount);
    boolean processPayment(Long bookingId, BigDecimal amount);
}
