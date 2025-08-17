package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CustomerDaoTest {
    @Test
    void testGeneratedCustomerDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/CustomerDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO customer (store_id, first_name, last_name, email, address_id, active, create_date) VALUES (:storeId, :firstName, :lastName, :email, :addressId, :active, :createDate)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@BindBean Customer customer);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM customer WHERE customer_id = :id\")"));
        assertTrue(content.contains("Customer findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM customer\")"));
        assertTrue(content.contains("List<Customer> findAll();"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM customer WHERE store_id = :storeId\")"));
        assertTrue(content.contains("List<Customer> findByStoreId(@Bind(\"storeId\") int storeId);"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE customer SET store_id = :storeId, first_name = :firstName, last_name = :lastName, email = :email, address_id = :addressId, active = :active, create_date = :createDate WHERE customer_id = :customerId\")"));
        assertTrue(content.contains("void update(@BindBean Customer customer);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM customer WHERE customer_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Customer;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}