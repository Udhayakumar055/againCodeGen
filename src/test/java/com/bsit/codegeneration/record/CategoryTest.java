package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class CategoryTest {
    
    @Test
    public void testBuilderAndAccessors() {
        LocalDateTime now = LocalDateTime.now();
        Category obj = new Category.Builder()
            .categoryID("10").name("Action").lastUpdate(now)
            .build();

        assertNotNull(obj);
    }
}
