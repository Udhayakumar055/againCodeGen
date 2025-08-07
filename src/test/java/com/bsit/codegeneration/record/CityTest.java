package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class CityTest {
    
    @Test
    public void testBuilderAndAccessors() {
        LocalDateTime now = LocalDateTime.now();
        City obj = new City.Builder()
            .cityID("202").city("Metropolis").countryID("91").lastUpdate(now)
            .build();

        assertNotNull(obj);
    }
}
