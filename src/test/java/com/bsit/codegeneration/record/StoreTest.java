
package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;


public class StoreTest {
    @Test
    public void testStoreBuilder() {
        Store.Store.Builder builder = new Store.Builder()
                ."S001"("S001")
                ."ST001"("ST001")
                ."A001"("A001")
                .LocalDateTime.now(LocalDateTime.now());
Store obj = builder.build();
        assertNotNull(obj);
        assertNotNull(obj.0());
        assertNotNull(obj.1());
        assertNotNull(obj.2());
        assertNotNull(obj.3());
    }
    
}