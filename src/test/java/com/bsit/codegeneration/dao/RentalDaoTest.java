package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class RentalDaoTest {
    @Test
    void testGeneratedRentalDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/RentalDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO rental (rental_date, inventory_id, customer_id, return_date, staff_id) VALUES (:rentalDate, :inventoryId, :customerId, :returnDate, :staffId)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@BindBean Rental rental);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM rental WHERE rental_id = :id\")"));
        assertTrue(content.contains("Rental findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM rental\")"));
        assertTrue(content.contains("List<Rental> findAll();"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM rental WHERE customer_id = :customerId\")"));
        assertTrue(content.contains("List<Rental> findByCustomerId(@Bind(\"customerId\") int customerId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM rental WHERE inventory_id = :inventoryId\")"));
        assertTrue(content.contains("List<Rental> findByInventoryId(@Bind(\"inventoryId\") int inventoryId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM rental WHERE staff_id = :staffId\")"));
        assertTrue(content.contains("List<Rental> findByStaffId(@Bind(\"staffId\") int staffId);"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE rental SET rental_date = :rentalDate, inventory_id = :inventoryId, customer_id = :customerId, return_date = :returnDate, staff_id = :staffId WHERE rental_id = :rentalId\")"));
        assertTrue(content.contains("void update(@BindBean Rental rental);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM rental WHERE rental_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Rental;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}
