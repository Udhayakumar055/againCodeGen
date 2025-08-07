
package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;


public class FilmCategoryTest {
    @Test
    public void testFilmCategoryBuilder() {
        FilmCategory.FilmCategory.Builder builder = new FilmCategory.Builder()
                ."F001"("F001")
                ."C001"("C001")
                .LocalDateTime.now(LocalDateTime.now());
FilmCategory obj = builder.build();
        assertNotNull(obj);
        assertNotNull(obj.0());
        assertNotNull(obj.1());
        assertNotNull(obj.2());
    }
    
}