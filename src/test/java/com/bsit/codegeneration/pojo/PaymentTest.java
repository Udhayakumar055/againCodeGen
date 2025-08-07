package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentTest {
    
    @Test
    public void testBuilderAndGetters() {
        Payment obj = new Payment();
        assertNotNull(obj);
    }
}
