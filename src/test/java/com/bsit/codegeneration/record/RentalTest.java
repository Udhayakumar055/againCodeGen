
package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;


public class RentalTest {
    @Test
    public void testRentalBuilder() {
        Rental.Rental.Builder builder = new Rental.Builder()
                ."R001"("R001")
                .LocalDateTime.now(LocalDateTime.now())
                ."I001"("I001")
                ."C001"("C001")
                .LocalDateTime.now(LocalDateTime.now())
                ."ST001"("ST001")
                .LocalDateTime.now(LocalDateTime.now());
Rental obj = builder.build();
        assertNotNull(obj);
        assertNotNull(obj.0());
        assertNotNull(obj.1());
        assertNotNull(obj.2());
        assertNotNull(obj.3());
        assertNotNull(obj.4());
        assertNotNull(obj.5());
        assertNotNull(obj.6());
    }
    
}