package com.nomadsync.payment.adapter;

import com.nomadsync.payment.port.PaymentPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
public class MockOKassaAdapter implements PaymentPort {
    @Override
    public String generatePaymentLink(Long bookingId, BigDecimal amount) {
        String token = UUID.randomUUID().toString().substring(0,8);
        String link = "https://pay.mock/okassa/booking/" + bookingId + "?t=" + token + "&a=" + amount;
        log.info("[OKassa] Generated payment link for booking {}: {}", bookingId, link);
        return link;
    }

    @Override
    public boolean processPayment(Long bookingId, BigDecimal amount) {
        log.info("[OKassa] Processing payment for booking {} amount {} -> SUCCESS", bookingId, amount);
        return true;
    }
}
