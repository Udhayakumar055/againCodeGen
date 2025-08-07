package com.bsit.codegeneration.pojo;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class CategoryTest {
    
    @Test
    public void testGettersAndSetters() {
        Category obj = new Category();
        // Add setter/getter test logic here
        assertNotNull(obj);
    }

    @Test
    public void testBuilderPattern() {
        Category obj = new Category.Builder().build();
        assertNotNull(obj);
    }

    @Test
    public void testEqualityAndHashCode() {
        Category obj1 = new Category.Builder().build();
        Category obj2 = new Category.Builder().build();
        assertEquals(obj1, obj2);
        assertEquals(obj1.hashCode(), obj2.hashCode());
    }

    @Test
    public void testToString() {
        Category obj = new Category.Builder().build();
        assertNotNull(obj.toString());
    }
}
