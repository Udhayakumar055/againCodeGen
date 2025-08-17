package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CountryDaoTest {
    @Test
    void testGeneratedCountryDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/CountryDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO country (country) VALUES (:country)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@Bind(\"country\") String country);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM country WHERE country_id = :id\")"));
        assertTrue(content.contains("Country findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM country\")"));
        assertTrue(content.contains("List<Country> findAll();"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE country SET country = :country WHERE country_id = :countryId\")"));
        assertTrue(content.contains("void update(@BindBean Country country);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM country WHERE country_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Country;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}
