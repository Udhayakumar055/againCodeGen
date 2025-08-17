package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.Payment;

public interface PaymentDao {

    @GetGeneratedKeys
    @SqlUpdate("INSERT INTO payment (customer_id, staff_id, rental_id, amount) VALUES (:customerID, :staffID, :rentalID, :amount)")
    public int insert(@BindBean Payment payment) {
    }

    @SqlQuery("SELECT * FROM payment WHERE payment_id = :id")
    public Payment findById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM payment")
    public List<Payment> findAll() {
    }

    @SqlUpdate("UPDATE payment SET customer_id = :customerID, staff_id = :staffID, rental_id = :rentalID, amount = :amount WHERE payment_id = :id")
    public void update(@BindBean Payment payment) {
    }

    @SqlUpdate("DELETE FROM payment WHERE payment_id = :id")
    public void deleteById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM payment WHERE customer_id = :customerID")
    public List<Payment> findByCustomerId(@Bind("customerID") int customerID) {
    }

    @SqlQuery("SELECT * FROM payment WHERE rental_id = :rentalID")
    public List<Payment> findByRentalId(@Bind("rentalID") int rentalID) {
    }

    @SqlQuery("SELECT * FROM payment WHERE staff_id = :staffID")
    public List<Payment> findByStaffId(@Bind("staffID") int staffID) {
    }
}
