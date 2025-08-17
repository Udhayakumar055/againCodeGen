package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FilmActorDaoTest {
    @Test
    void testGeneratedFilmActorDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/FilmActorDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO film_actor (actor_id, film_id) VALUES (:actorId, :filmId)\")"));
        assertTrue(content.contains("void insert(@Bind(\"actorId\") int actorId, @Bind(\"filmId\") int filmId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film_actor WHERE actor_id = :actorId AND film_id = :filmId\")"));
        assertTrue(content.contains("FilmActor findByActorAndFilm(@Bind(\"actorId\") int actorId, @Bind(\"filmId\") int filmId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film_actor WHERE actor_id = :actorId\")"));
        assertTrue(content.contains("List<FilmActor> findByActorId(@Bind(\"actorId\") int actorId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film_actor WHERE film_id = :filmId\")"));
        assertTrue(content.contains("List<FilmActor> findByFilmId(@Bind(\"filmId\") int filmId);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM film_actor WHERE actor_id = :actorId AND film_id = :filmId\")"));
        assertTrue(content.contains("void delete(@Bind(\"actorId\") int actorId, @Bind(\"filmId\") int filmId);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.FilmActor;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}