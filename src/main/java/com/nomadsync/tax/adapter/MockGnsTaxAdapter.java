package com.nomadsync.tax.adapter;

import com.nomadsync.tax.port.TaxPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
public class MockGnsTaxAdapter implements TaxPort {
    @Override
    public String registerFiscalReceipt(Long bookingId, BigDecimal amount) {
        String fiscalId = "FISC-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
        log.info("[GNS TAX] Registered fiscal receipt for booking {} amount {} -> fiscalId={}", bookingId, amount, fiscalId);
        return fiscalId;
    }
}
