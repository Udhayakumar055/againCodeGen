package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class AddressTest {
    
    @Test
    public void testBuilderAndAccessors() {
        LocalDateTime now = LocalDateTime.now();
        Address obj = new Address.Builder()
            .addressID("1").address("Main St").address2("Apt 1").district("District 9").cityID("101").postalCode("12345").phone("9876543210").lastUpdate(now)
            .build();

        assertNotNull(obj);
    }
}
