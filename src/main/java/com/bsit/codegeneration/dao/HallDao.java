package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Hall;
import com.bsit.codegeneration.mapper.HallMapper;

@RegisterRowMapper(HallMapper.class)
public interface HallDao {

    @SqlQuery("SELECT * FROM hall")
    public List<Hall> findAll();

    @SqlQuery("SELECT * FROM hall WHERE id = :id")
    public Optional<Hall> findById(@Bind("id") String id);

    @SqlUpdate("INSERT INTO hall (id, address, capacity, city, contact_no, hallid, hall_name, hallcost, hallservice, image, id, hallId, hallname, cost, capacity, address, service, contactNo, image, city) VALUES (:id, :address, :capacity, :city, :contact_no, :hallid, :hall_name, :hallcost, :hallservice, :image, :id, :hallId, :hallname, :cost, :capacity, :address, :service, :contactNo, :image, :city)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Hall entity);

    @SqlUpdate("UPDATE hall SET id = :id, address = :address, capacity = :capacity, city = :city, contact_no = :contact_no, hallid = :hallid, hall_name = :hall_name, hallcost = :hallcost, hallservice = :hallservice, image = :image, id = :id, hallId = :hallId, hallname = :hallname, cost = :cost, capacity = :capacity, address = :address, service = :service, contactNo = :contactNo, image = :image, city = :city WHERE id = :id")
    public int update(@BindBean() Hall entity);

    @SqlUpdate("DELETE FROM hall WHERE id = :id")
    public int delete(@Bind("id") String id);
}
