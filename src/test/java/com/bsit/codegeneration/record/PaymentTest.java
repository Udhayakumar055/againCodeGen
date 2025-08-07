
package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;


public class PaymentTest {
    @Test
    public void testPaymentBuilder() {
        Payment.Payment.Builder builder = new Payment.Builder()
                ."P001"("P001")
                ."C001"("C001")
                ."ST001"("ST001")
                ."R001"("R001")
                .100L(100L)
                .LocalDateTime.now(LocalDateTime.now());
Payment obj = builder.build();
        assertNotNull(obj);
        assertNotNull(obj.0());
        assertNotNull(obj.1());
        assertNotNull(obj.2());
        assertNotNull(obj.3());
        assertNotNull(obj.4());
        assertNotNull(obj.5());
    }
    
}