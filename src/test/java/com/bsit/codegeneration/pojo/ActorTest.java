package com.bsit.codegeneration.pojo;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class ActorTest {
    
    @Test
    public void testGettersAndSetters() {
        Actor obj = new Actor();
        // Add setter/getter test logic here
        assertNotNull(obj);
    }

    @Test
    public void testBuilderPattern() {
        Actor obj = new Actor.Builder().build();
        assertNotNull(obj);
    }

    @Test
    public void testEqualityAndHashCode() {
        Actor obj1 = new Actor.Builder().build();
        Actor obj2 = new Actor.Builder().build();
        assertEquals(obj1, obj2);
        assertEquals(obj1.hashCode(), obj2.hashCode());
    }

    @Test
    public void testToString() {
        Actor obj = new Actor.Builder().build();
        assertNotNull(obj.toString());
    }
}
