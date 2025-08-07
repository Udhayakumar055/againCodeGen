package com.bsit.codegeneration.pojo;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class CityTest {
    
    @Test
    public void testGettersAndSetters() {
        City obj = new City();
        // Add setter/getter test logic here
        assertNotNull(obj);
    }

    @Test
    public void testBuilderPattern() {
        City obj = new City.Builder().build();
        assertNotNull(obj);
    }

    @Test
    public void testEqualityAndHashCode() {
        City obj1 = new City.Builder().build();
        City obj2 = new City.Builder().build();
        assertEquals(obj1, obj2);
        assertEquals(obj1.hashCode(), obj2.hashCode());
    }

    @Test
    public void testToString() {
        City obj = new City.Builder().build();
        assertNotNull(obj.toString());
    }
}
