package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Payment;

@RegisterBeanMapper(Payment.class)
public interface PaymentDao {

    @SqlUpdate("INSERT INTO payment (payment_id, customer_id, staff_id, rental_id, amount, payment_date, last_update) VALUES (:payment_id, :customer_id, :staff_id, :rental_id, :amount, :payment_date, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Payment entity) {
    }

    @SqlQuery("SELECT * FROM payment WHERE payment_id = :id")
    @Bind("id")
    public Payment findById(int id) {
    }

    @SqlQuery("SELECT * FROM payment")
    public List<Payment> findAll() {
    }

    @SqlUpdate("UPDATE payment SET customer_id = :customer_id, staff_id = :staff_id, rental_id = :rental_id, amount = :amount, payment_date = :payment_date, last_update = :last_update WHERE payment_id = :payment_id")
    @BindBean
    public void update(Payment entity) {
    }

    @SqlUpdate("DELETE FROM payment WHERE payment_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM payment WHERE customer_id = :id")
    @Bind("id")
    public List<Payment> findByCustomerId(int id) {
    }

    @SqlQuery("SELECT * FROM payment WHERE rental_id = :id")
    @Bind("id")
    public List<Payment> findByRentalId(int id) {
    }

    @SqlQuery("SELECT * FROM payment WHERE staff_id = :id")
    @Bind("id")
    public List<Payment> findByStaffId(int id) {
    }
}
