package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PaymentDaoTest {
    @Test
    void testGeneratedPaymentDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/PaymentDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO payment (customer_id, staff_id, rental_id, amount, payment_date) VALUES (:customerId, :staffId, :rentalId, :amount, :paymentDate)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@BindBean Payment payment);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM payment WHERE payment_id = :id\")"));
        assertTrue(content.contains("Payment findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM payment\")"));
        assertTrue(content.contains("List<Payment> findAll();"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM payment WHERE customer_id = :customerId\")"));
        assertTrue(content.contains("List<Payment> findByCustomerId(@Bind(\"customerId\") int customerId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM payment WHERE rental_id = :rentalId\")"));
        assertTrue(content.contains("List<Payment> findByRentalId(@Bind(\"rentalId\") int rentalId);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM payment WHERE staff_id = :staffId\")"));
        assertTrue(content.contains("List<Payment> findByStaffId(@Bind(\"staffId\") int staffId);"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE payment SET customer_id = :customerId, staff_id = :staffId, rental_id = :rentalId, amount = :amount, payment_date = :paymentDate WHERE payment_id = :paymentId\")"));
        assertTrue(content.contains("void update(@BindBean Payment payment);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM payment WHERE payment_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Payment;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}