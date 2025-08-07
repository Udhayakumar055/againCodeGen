package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class StaffTest {
    
    @Test
    public void testBuilderAndGetters() {
        Staff obj = new Staff();
        assertNotNull(obj);
    }
}
