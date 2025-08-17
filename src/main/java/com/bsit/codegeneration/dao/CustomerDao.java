package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.Customer;

public interface CustomerDao {

    @GetGeneratedKeys
    @SqlUpdate("INSERT INTO customer (store_id, first_name, last_name, email, address_id, active, create_date) VALUES (:storeID, :firstName, :lastName, :email, :addressID, :active, :createDate)")
    public int insert(@BindBean Customer customer) {
    }

    @SqlQuery("SELECT * FROM customer WHERE customer_id = :id")
    public Customer findById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM customer")
    public List<Customer> findAll() {
    }

    @SqlUpdate("UPDATE customer SET store_id = :storeID, first_name = :firstName, last_name = :lastName, email = :email, address_id = :addressID, active = :active, create_date = :createDate WHERE customer_id = :id")
    public void update(@BindBean Customer customer) {
    }

    @SqlUpdate("DELETE FROM customer WHERE customer_id = :id")
    public void deleteById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM customer WHERE address_id = :addressID")
    public List<Customer> findByAddressId(@Bind("addressID") int addressID) {
    }

    @SqlQuery("SELECT * FROM customer WHERE store_id = :storeID")
    public List<Customer> findByStoreId(@Bind("storeID") int storeID) {
    }
}
