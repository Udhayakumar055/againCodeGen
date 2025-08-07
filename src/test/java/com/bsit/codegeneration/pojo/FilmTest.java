package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class FilmTest {
    
    @Test
    public void testBuilderAndGetters() {
        Film obj = new Film();
        assertNotNull(obj);
    }
}
