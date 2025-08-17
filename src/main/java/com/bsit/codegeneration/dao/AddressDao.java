package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.Address;

public interface AddressDao {

    @GetGeneratedKeys
    @SqlUpdate("INSERT INTO address (address, address2, district, city_id, postal_code, phone) VALUES (:address, :address2, :district, :cityID, :postalCode, :phone)")
    public int insert(@BindBean Address address) {
    }

    @SqlQuery("SELECT * FROM address WHERE address_id = :id")
    public Address findById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM address")
    public List<Address> findAll() {
    }

    @SqlUpdate("UPDATE address SET address = :address, address2 = :address2, district = :district, city_id = :cityID, postal_code = :postalCode, phone = :phone WHERE address_id = :id")
    public void update(@BindBean Address address) {
    }

    @SqlUpdate("DELETE FROM address WHERE address_id = :id")
    public void deleteById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM address WHERE city_id = :cityID")
    public List<Address> findByCityId(@Bind("cityID") int cityID) {
    }
}
