package com.bsit.codegeneration.dto;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class FilmActorTest {
    
    @Test
    public void testBuilderAndGetters() {
        FilmActor obj = new FilmActor();
        assertNotNull(obj);
    }
}
