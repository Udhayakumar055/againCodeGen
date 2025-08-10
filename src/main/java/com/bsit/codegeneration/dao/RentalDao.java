package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Rental;

@RegisterBeanMapper(Rental.class)
public interface RentalDao {

    @SqlUpdate("INSERT INTO rental (rental_id, rental_date, inventory_id, customer_id, return_date, staff_id, last_update) VALUES (:rental_id, :rental_date, :inventory_id, :customer_id, :return_date, :staff_id, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Rental entity) {
    }

    @SqlQuery("SELECT * FROM rental WHERE rental_id = :id")
    @Bind("id")
    public Rental findById(int id) {
    }

    @SqlQuery("SELECT * FROM rental")
    public List<Rental> findAll() {
    }

    @SqlUpdate("UPDATE rental SET rental_date = :rental_date, inventory_id = :inventory_id, customer_id = :customer_id, return_date = :return_date, staff_id = :staff_id, last_update = :last_update WHERE rental_id = :rental_id")
    @BindBean
    public void update(Rental entity) {
    }

    @SqlUpdate("DELETE FROM rental WHERE rental_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM rental WHERE customer_id = :id")
    @Bind("id")
    public List<Rental> findByCustomerId(int id) {
    }

    @SqlQuery("SELECT * FROM rental WHERE inventory_id = :id")
    @Bind("id")
    public List<Rental> findByInventoryId(int id) {
    }

    @SqlQuery("SELECT * FROM rental WHERE staff_id = :id")
    @Bind("id")
    public List<Rental> findByStaffId(int id) {
    }

    @SqlQuery("SELECT * FROM payment WHERE rental_id = :id")
    @Bind("id")
    public List<Rental> findByRentalId(int id) {
    }
}
