package com.bsit.codegeneration.pojo;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class AddressTest {
    
    @Test
    public void testGettersAndSetters() {
        Address obj = new Address();
        // Add setter/getter test logic here
        assertNotNull(obj);
    }

    @Test
    public void testBuilderPattern() {
        Address obj = new Address.Builder().build();
        assertNotNull(obj);
    }

    @Test
    public void testEqualityAndHashCode() {
        Address obj1 = new Address.Builder().build();
        Address obj2 = new Address.Builder().build();
        assertEquals(obj1, obj2);
        assertEquals(obj1.hashCode(), obj2.hashCode());
    }

    @Test
    public void testToString() {
        Address obj = new Address.Builder().build();
        assertNotNull(obj.toString());
    }
}
