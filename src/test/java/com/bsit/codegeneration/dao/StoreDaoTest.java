package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class StoreDaoTest {
    @Test
    void testGeneratedStoreDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/StoreDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO store (manager_staff_id, address_id) VALUES (:managerStaffId, :addressId)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@Bind(\"managerStaffId\") int managerStaffId, @Bind(\"addressId\") int addressId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM store WHERE store_id = :id\")"));
        assertTrue(content.contains("Store findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM store\")"));
        assertTrue(content.contains("List<Store> findAll();"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE store SET manager_staff_id = :managerStaffId, address_id = :addressId WHERE store_id = :storeId\")"));
        assertTrue(content.contains("void update(@BindBean Store store);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM store WHERE store_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Store;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}