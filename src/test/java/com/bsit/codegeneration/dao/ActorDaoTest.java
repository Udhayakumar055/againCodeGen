package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ActorDaoTest {
    @Test
    void testGeneratedActorDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/ActorDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO actor (first_name, last_name) VALUES (:firstName, :lastName)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@Bind(\"firstName\") String firstName, @Bind(\"lastName\") String lastName);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM actor WHERE actor_id = :id\")"));
        assertTrue(content.contains("Actor findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM actor\")"));
        assertTrue(content.contains("List<Actor> findAll();"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE actor SET first_name = :firstName, last_name = :lastName WHERE actor_id = :actorId\")"));
        assertTrue(content.contains("void update(@BindBean Actor actor);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM actor WHERE actor_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Actor;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}
