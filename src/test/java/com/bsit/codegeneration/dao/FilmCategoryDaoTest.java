package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FilmCategoryDaoTest {
    @Test
    void testGeneratedFilmCategoryDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/FilmCategoryDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO film_category (film_id, category_id) VALUES (:filmId, :categoryId)\")"));
        assertTrue(content.contains("void insert(@Bind(\"filmId\") int filmId, @Bind(\"categoryId\") int categoryId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film_category WHERE film_id = :filmId AND category_id = :categoryId\")"));
        assertTrue(content.contains("FilmCategory findByFilmAndCategory(@Bind(\"filmId\") int filmId, @Bind(\"categoryId\") int categoryId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film_category WHERE film_id = :filmId\")"));
        assertTrue(content.contains("List<FilmCategory> findByFilmId(@Bind(\"filmId\") int filmId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM film_category WHERE category_id = :categoryId\")"));
        assertTrue(content.contains("List<FilmCategory> findByCategoryId(@Bind(\"categoryId\") int categoryId);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM film_category WHERE film_id = :filmId AND category_id = :categoryId\")"));
        assertTrue(content.contains("void delete(@Bind(\"filmId\") int filmId, @Bind(\"categoryId\") int categoryId);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.FilmCategory;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}
