package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Address;

@RegisterBeanMapper(Address.class)
public interface AddressDao {

    @SqlUpdate("INSERT INTO address (address_id, address, address2, district, city_id, postal_code, phone, last_update) VALUES (:address_id, :address, :address2, :district, :city_id, :postal_code, :phone, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Address entity) {
    }

    @SqlQuery("SELECT * FROM address WHERE address_id = :id")
    @Bind("id")
    public Address findById(int id) {
    }

    @SqlQuery("SELECT * FROM address")
    public List<Address> findAll() {
    }

    @SqlUpdate("UPDATE address SET address = :address, address2 = :address2, district = :district, city_id = :city_id, postal_code = :postal_code, phone = :phone, last_update = :last_update WHERE address_id = :address_id")
    @BindBean
    public void update(Address entity) {
    }

    @SqlUpdate("DELETE FROM address WHERE address_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM address WHERE city_id = :id")
    @Bind("id")
    public List<Address> findByCityId(int id) {
    }

    @SqlQuery("SELECT * FROM customer WHERE address_id = :id")
    @Bind("id")
    public List<Address> findByAddressId(int id) {
    }
}
