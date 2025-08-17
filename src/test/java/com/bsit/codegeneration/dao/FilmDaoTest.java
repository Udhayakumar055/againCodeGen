package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FilmDaoTest {
    @Test
    void testGeneratedFilmDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/FilmDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO film (title, description, release_year, language_id, original_language_id, rental_duration, rental_rate, length, replacement_cost, rating, special_features) VALUES (:title, :description, :releaseYear, :languageId, :originalLanguageId, :rentalDuration, :rentalRate, :length, :replacementCost, :rating, :specialFeatures)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@BindBean Film film);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film WHERE film_id = :id\")"));
        assertTrue(content.contains("Film findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film\")"));
        assertTrue(content.contains("List<Film> findAll();"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film WHERE language_id = :languageId\")"));
        assertTrue(content.contains("List<Film> findByLanguageId(@Bind(\"languageId\") int languageId);"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE film SET title = :title, description = :description, release_year = :releaseYear, language_id = :languageId, original_language_id = :originalLanguageId, rental_duration = :rentalDuration, rental_rate = :rentalRate, length = :length, replacement_cost = :replacementCost, rating = :rating, special_features = :specialFeatures WHERE film_id = :filmId\")"));
        assertTrue(content.contains("void update(@BindBean Film film);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM film WHERE film_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Film;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}