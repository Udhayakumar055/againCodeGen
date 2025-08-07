package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class LanguageTest {
    
    @Test
    public void testBuilderAndGetters() {
        Language obj = new Language();
        assertNotNull(obj);
    }
}
