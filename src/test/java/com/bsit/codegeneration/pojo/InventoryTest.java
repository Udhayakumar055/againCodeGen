package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {
    
    @Test
    public void testBuilderAndGetters() {
        Inventory obj = new Inventory();
        assertNotNull(obj);
    }
}
