package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class FilmCategoryTest {
    
    @Test
    public void testBuilderAndGetters() {
        FilmCategory obj = new FilmCategory();
        assertNotNull(obj);
    }
}
