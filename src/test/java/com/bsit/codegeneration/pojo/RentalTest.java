package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class RentalTest {
    
    @Test
    public void testBuilderAndGetters() {
        Rental obj = new Rental();
        assertNotNull(obj);
    }
}
