package com.bsit.codegeneration.dao;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class AddressDaoTest {
    @Test
    void testGeneratedAddressDao() throws IOException {
        Path path = Path.of("src/main/java/com/bsit/codegeneration/dao/AddressDao.java");
        String content = Files.readString(path);
        assertTrue(content.contains("@SqlUpdate(\"INSERT INTO address (address, address2, district, city_id, postal_code, phone) VALUES (:address, :address2, :district, :cityId, :postalCode, :phone)\")"));
        assertTrue(content.contains("@GetGeneratedKeys"));
        assertTrue(content.contains("int insert(@BindBean Address address);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM address WHERE address_id = :id\")"));
        assertTrue(content.contains("Address findById(@Bind(\"id\") int id);"));
        assertTrue(content.contains("@SqlQuery(\"SELECT * FROM address\")"));
        assertTrue(content.contains("List<Address> findAll();"));
        assertTrue(content.contains("@SqlUpdate(\"UPDATE address SET address = :address, address2 = :address2, district = :district, city_id = :cityId, postal_code = :postalCode, phone = :phone WHERE address_id = :addressId\")"));
        assertTrue(content.contains("void update(@BindBean Address address);"));
        assertTrue(content.contains("@SqlUpdate(\"DELETE FROM address WHERE address_id = :id\")"));
        assertTrue(content.contains("void deleteById(@Bind(\"id\") int id);"));
        // Ensure no method bodies
        assertFalse(content.contains("{"));
        assertFalse(content.contains("}"));
        // Ensure correct imports
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.Bind;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.customizer.BindBean;"));
        assertTrue(content.contains("import org.jdbi.v3.sqlobject.statement.*;"));
        assertTrue(content.contains("import com.bsit.codegeneration.entity.Address;"));
        assertTrue(content.contains("import java.util.List;"));
    }
}
