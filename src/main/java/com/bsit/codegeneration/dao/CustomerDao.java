package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Customer;

@RegisterBeanMapper(Customer.class)
public interface CustomerDao {

    @SqlUpdate("INSERT INTO customer (customer_id, store_id, first_name, last_name, email, address_id, active, create_date, last_update) VALUES (:customer_id, :store_id, :first_name, :last_name, :email, :address_id, :active, :create_date, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Customer entity) {
    }

    @SqlQuery("SELECT * FROM customer WHERE customer_id = :id")
    @Bind("id")
    public Customer findById(int id) {
    }

    @SqlQuery("SELECT * FROM customer")
    public List<Customer> findAll() {
    }

    @SqlUpdate("UPDATE customer SET store_id = :store_id, first_name = :first_name, last_name = :last_name, email = :email, address_id = :address_id, active = :active, create_date = :create_date, last_update = :last_update WHERE customer_id = :customer_id")
    @BindBean
    public void update(Customer entity) {
    }

    @SqlUpdate("DELETE FROM customer WHERE customer_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM customer WHERE address_id = :id")
    @Bind("id")
    public List<Customer> findByAddressId(int id) {
    }

    @SqlQuery("SELECT * FROM customer WHERE store_id = :id")
    @Bind("id")
    public List<Customer> findByStoreId(int id) {
    }

    @SqlQuery("SELECT * FROM payment WHERE customer_id = :id")
    @Bind("id")
    public List<Customer> findByCustomerId(int id) {
    }
}
