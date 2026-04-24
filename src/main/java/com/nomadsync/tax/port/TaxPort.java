package com.nomadsync.tax.port;

import java.math.BigDecimal;

public interface TaxPort {
    String registerFiscalReceipt(Long bookingId, BigDecimal amount);
}
