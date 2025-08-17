package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class LanguageDaoTest {
    @Test
    void testGeneratedLanguageDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/LanguageDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO language (name) VALUES (:name)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@Bind(\"name\") String name);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM language WHERE language_id = :id\")"));
        assertTrue(content.contains("Language findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM language\")"));
        assertTrue(content.contains("List<Language> findAll();"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE language SET name = :name WHERE language_id = :languageId\")"));
        assertTrue(content.contains("void update(@BindBean Language language);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM language WHERE language_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Language;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}
