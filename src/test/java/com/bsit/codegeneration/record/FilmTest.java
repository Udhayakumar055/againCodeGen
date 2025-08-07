
package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;


public class FilmTest {
    @Test
    public void testFilmBuilder() {
        Film.Film.Builder builder = new Film.Builder()
                ."F001"("F001")
                ."Title"("Title")
                ."Desc"("Desc")
                ."2022"("2022")
                ."EN"("EN")
                ."FR"("FR")
                ."5"("5")
                .4L(4L)
                ."120"("120")
                .20L(20L)
                ."PG"("PG")
                ."Feature1"("Feature1")
                .LocalDateTime.now(LocalDateTime.now());
Film obj = builder.build();
        assertNotNull(obj);
        assertNotNull(obj.0());
        assertNotNull(obj.1());
        assertNotNull(obj.2());
        assertNotNull(obj.3());
        assertNotNull(obj.4());
        assertNotNull(obj.5());
        assertNotNull(obj.6());
        assertNotNull(obj.7());
        assertNotNull(obj.8());
        assertNotNull(obj.9());
        assertNotNull(obj.10());
        assertNotNull(obj.11());
        assertNotNull(obj.12());
    }
    
}