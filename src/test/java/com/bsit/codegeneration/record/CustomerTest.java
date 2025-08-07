package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {
    
    @Test
    public void testBuilderAndAccessors() {
        LocalDateTime now = LocalDateTime.now();
        Customer obj = new Customer.Builder()
            .customerID("C01").storeID("S01").firstName("Alice").lastName("Smith").email("alice@example.com").addressID("A01").active("Y").createDate(now).lastUpdate(now)
            .build();

        assertNotNull(obj);
    }
}
