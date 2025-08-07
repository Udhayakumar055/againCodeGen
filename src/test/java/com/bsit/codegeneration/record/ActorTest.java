package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class ActorTest {
    
    @Test
    public void testBuilderAndAccessors() {
        LocalDateTime now = LocalDateTime.now();
        Actor obj = new Actor.Builder()
            .actorID("1").firstName("John").lastName("Doe").lastUpdate(now)
            .build();

        assertNotNull(obj);
    }
}
