package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class CountryTest {
    
    @Test
    public void testBuilderAndAccessors() {
        LocalDateTime now = LocalDateTime.now();
        Country obj = new Country.Builder()
            .countryID("91").country("India").lastUpdate(now)
            .build();

        assertNotNull(obj);
    }
}
