package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.Rental;

public interface RentalDao {

    @GetGeneratedKeys
    @SqlUpdate("INSERT INTO rental (inventory_id, customer_id, return_date, staff_id) VALUES (:inventoryID, :customerID, :returnDate, :staffID)")
    public int insert(@BindBean Rental rental) {
    }

    @SqlQuery("SELECT * FROM rental WHERE rental_id = :id")
    public Rental findById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM rental")
    public List<Rental> findAll() {
    }

    @SqlUpdate("UPDATE rental SET inventory_id = :inventoryID, customer_id = :customerID, return_date = :returnDate, staff_id = :staffID WHERE rental_id = :id")
    public void update(@BindBean Rental rental) {
    }

    @SqlUpdate("DELETE FROM rental WHERE rental_id = :id")
    public void deleteById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM rental WHERE customer_id = :customerID")
    public List<Rental> findByCustomerId(@Bind("customerID") int customerID) {
    }

    @SqlQuery("SELECT * FROM rental WHERE inventory_id = :inventoryID")
    public List<Rental> findByInventoryId(@Bind("inventoryID") int inventoryID) {
    }

    @SqlQuery("SELECT * FROM rental WHERE staff_id = :staffID")
    public List<Rental> findByStaffId(@Bind("staffID") int staffID) {
    }
}
