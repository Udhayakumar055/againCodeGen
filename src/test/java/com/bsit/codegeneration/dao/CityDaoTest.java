package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CityDaoTest {
    @Test
    void testGeneratedCityDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/CityDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO city (city, country_id) VALUES (:city, :countryId)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@Bind(\"city\") String city, @Bind(\"countryId\") int countryId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM city WHERE city_id = :id\")"));
        assertTrue(content.contains("City findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM city\")"));
        assertTrue(content.contains("List<City> findAll();"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM city WHERE country_id = :countryId\")"));
        assertTrue(content.contains("List<City> findByCountryId(@Bind(\"countryId\") int countryId);"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE city SET city = :city, country_id = :countryId WHERE city_id = :cityId\")"));
        assertTrue(content.contains("void update(@BindBean City city);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM city WHERE city_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.City;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}