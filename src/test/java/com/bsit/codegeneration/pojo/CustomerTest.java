package com.bsit.codegeneration.pojo;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class CustomerTest {
    
    @Test
    public void testGettersAndSetters() {
        Customer obj = new Customer();
        // Add setter/getter test logic here
        assertNotNull(obj);
    }

    @Test
    public void testBuilderPattern() {
        Customer obj = new Customer.Builder().build();
        assertNotNull(obj);
    }

    @Test
    public void testEqualityAndHashCode() {
        Customer obj1 = new Customer.Builder().build();
        Customer obj2 = new Customer.Builder().build();
        assertEquals(obj1, obj2);
        assertEquals(obj1.hashCode(), obj2.hashCode());
    }

    @Test
    public void testToString() {
        Customer obj = new Customer.Builder().build();
        assertNotNull(obj.toString());
    }
}
