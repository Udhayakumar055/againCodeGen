package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Payment;
import com.bsit.codegeneration.mapper.PaymentMapper;

@RegisterRowMapper(PaymentMapper.class)
public interface PaymentDao {

    @SqlQuery("SELECT * FROM payment")
    public List<Payment> findAll();

    @SqlQuery("SELECT * FROM payment WHERE id = :id")
    public Optional<Payment> findById(@Bind("id") String id);

    @SqlUpdate("INSERT INTO payment (id, card_no, cost, cvv, email, expairy_date, user_id, id, cost, cardno, cvv, expairydate, userid, email) VALUES (:id, :card_no, :cost, :cvv, :email, :expairy_date, :user_id, :id, :cost, :cardno, :cvv, :expairydate, :userid, :email)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Payment entity);

    @SqlUpdate("UPDATE payment SET id = :id, card_no = :card_no, cost = :cost, cvv = :cvv, email = :email, expairy_date = :expairy_date, user_id = :user_id, id = :id, cost = :cost, cardno = :cardno, cvv = :cvv, expairydate = :expairydate, userid = :userid, email = :email WHERE id = :id")
    public int update(@BindBean() Payment entity);

    @SqlUpdate("DELETE FROM payment WHERE id = :id")
    public int delete(@Bind("id") String id);
}
