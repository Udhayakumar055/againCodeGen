package com.bsit.codegeneration.pojo;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class CountryTest {
    
    @Test
    public void testGettersAndSetters() {
        Country obj = new Country();
        // Add setter/getter test logic here
        assertNotNull(obj);
    }

    @Test
    public void testBuilderPattern() {
        Country obj = new Country.Builder().build();
        assertNotNull(obj);
    }

    @Test
    public void testEqualityAndHashCode() {
        Country obj1 = new Country.Builder().build();
        Country obj2 = new Country.Builder().build();
        assertEquals(obj1, obj2);
        assertEquals(obj1.hashCode(), obj2.hashCode());
    }

    @Test
    public void testToString() {
        Country obj = new Country.Builder().build();
        assertNotNull(obj.toString());
    }
}
