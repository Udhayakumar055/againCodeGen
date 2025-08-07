package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class StoreTest {
    
    @Test
    public void testBuilderAndGetters() {
        Store obj = new Store();
        assertNotNull(obj);
    }
}
