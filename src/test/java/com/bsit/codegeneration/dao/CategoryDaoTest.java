package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CategoryDaoTest {
    @Test
    void testGeneratedCategoryDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/CategoryDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO category (name) VALUES (:name)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@Bind(\"name\") String name);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM category WHERE category_id = :id\")"));
        assertTrue(content.contains("Category findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM category\")"));
        assertTrue(content.contains("List<Category> findAll();"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE category SET name = :name WHERE category_id = :categoryId\")"));
        assertTrue(content.contains("void update(@BindBean Category category);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM category WHERE category_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Category;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}