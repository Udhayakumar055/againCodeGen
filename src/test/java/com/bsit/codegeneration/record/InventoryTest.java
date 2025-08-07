
package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;


public class InventoryTest {
    @Test
    public void testInventoryBuilder() {
        Inventory.Inventory.Builder builder = new Inventory.Builder()
                ."I001"("I001")
                ."F001"("F001")
                ."S001"("S001")
                .LocalDateTime.now(LocalDateTime.now());
Inventory obj = builder.build();
        assertNotNull(obj);
        assertNotNull(obj.0());
        assertNotNull(obj.1());
        assertNotNull(obj.2());
        assertNotNull(obj.3());
    }
    
}