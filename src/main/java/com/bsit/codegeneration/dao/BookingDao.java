package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Booking;
import com.bsit.codegeneration.mapper.BookingMapper;

@RegisterRowMapper(BookingMapper.class)
public interface BookingDao {

    @SqlQuery("SELECT * FROM booking")
    public List<Booking> findAll();

    @SqlQuery("SELECT * FROM booking WHERE id = :id")
    public Optional<Booking> findById(@Bind("id") String id);

    @SqlUpdate("INSERT INTO booking (id, cost, date, email, hall_name, hid, name, payment, status, type, user_id, id, name, email, hallname, cost, type, date, userid, hid, status, payment) VALUES (:id, :cost, :date, :email, :hall_name, :hid, :name, :payment, :status, :type, :user_id, :id, :name, :email, :hallname, :cost, :type, :date, :userid, :hid, :status, :payment)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Booking entity);

    @SqlUpdate("UPDATE booking SET id = :id, cost = :cost, date = :date, email = :email, hall_name = :hall_name, hid = :hid, name = :name, payment = :payment, status = :status, type = :type, user_id = :user_id, id = :id, name = :name, email = :email, hallname = :hallname, cost = :cost, type = :type, date = :date, userid = :userid, hid = :hid, status = :status, payment = :payment WHERE id = :id")
    public int update(@BindBean() Booking entity);

    @SqlUpdate("DELETE FROM booking WHERE id = :id")
    public int delete(@Bind("id") String id);
}
