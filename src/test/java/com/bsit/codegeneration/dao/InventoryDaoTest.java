package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class InventoryDaoTest {
    @Test
    void testGeneratedInventoryDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/InventoryDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO inventory (film_id, store_id) VALUES (:filmId, :storeId)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@Bind(\"filmId\") int filmId, @Bind(\"storeId\") int storeId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM inventory WHERE inventory_id = :id\")"));
        assertTrue(content.contains("Inventory findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM inventory\")"));
        assertTrue(content.contains("List<Inventory> findAll();"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM inventory WHERE film_id = :filmId\")"));
        assertTrue(content.contains("List<Inventory> findByFilmId(@Bind(\"filmId\") int filmId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM inventory WHERE store_id = :storeId\")"));
        assertTrue(content.contains("List<Inventory> findByStoreId(@Bind(\"storeId\") int storeId);"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE inventory SET film_id = :filmId, store_id = :storeId WHERE inventory_id = :inventoryId\")"));
        assertTrue(content.contains("void update(@BindBean Inventory inventory);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM inventory WHERE inventory_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Inventory;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}