package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Employees;
import com.bsit.codegeneration.mapper.EmployeesMapper;

@RegisterRowMapper(EmployeesMapper.class)
public interface EmployeesDao {

    @SqlQuery("SELECT * FROM employees")
    public List<Employees> findAll();

    @SqlQuery("SELECT * FROM employees WHERE id = :id")
    public Optional<Employees> findById(@Bind("id") String id);

    @SqlUpdate("INSERT INTO employees (id, email, first_name, last_name, id, email, first_name, last_name) VALUES (:id, :email, :first_name, :last_name, :id, :email, :first_name, :last_name)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Employees entity);

    @SqlUpdate("UPDATE employees SET id = :id, email = :email, first_name = :first_name, last_name = :last_name, id = :id, email = :email, first_name = :first_name, last_name = :last_name WHERE id = :id")
    public int update(@BindBean() Employees entity);

    @SqlUpdate("DELETE FROM employees WHERE id = :id")
    public int delete(@Bind("id") String id);
}
