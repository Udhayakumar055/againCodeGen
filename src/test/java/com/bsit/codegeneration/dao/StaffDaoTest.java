package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class StaffDaoTest {
    @Test
    void testGeneratedStaffDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/StaffDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO staff (first_name, last_name, address_id, picture, email, store_id, active, username, password) VALUES (:firstName, :lastName, :addressId, :picture, :email, :storeId, :active, :username, :password)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@BindBean Staff staff);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM staff WHERE staff_id = :id\")"));
        assertTrue(content.contains("Staff findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM staff\")"));
        assertTrue(content.contains("List<Staff> findAll();"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM staff WHERE store_id = :storeId\")"));
        assertTrue(content.contains("List<Staff> findByStoreId(@Bind(\"storeId\") int storeId);"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE staff SET first_name = :firstName, last_name = :lastName, address_id = :addressId, picture = :picture, email = :email, store_id = :storeId, active = :active, username = :username, password = :password WHERE staff_id = :staffId\")"));
        assertTrue(content.contains("void update(@BindBean Staff staff);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM staff WHERE staff_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Staff;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}