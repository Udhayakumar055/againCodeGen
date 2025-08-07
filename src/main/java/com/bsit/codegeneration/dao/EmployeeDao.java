package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Employee;
import com.bsit.codegeneration.mapper.EmployeeMapper;

@RegisterRowMapper(EmployeeMapper.class)
public interface EmployeeDao {

    @SqlQuery("SELECT * FROM employee")
    public List<Employee> findAll();

    @SqlQuery("SELECT * FROM employee WHERE emp_id = :emp_id")
    public Optional<Employee> findById(@Bind("emp_id") Long emp_id);

    @SqlUpdate("INSERT INTO employee (emp_id, name, date_of_birth, salary, is_active, gender, bio, rating, created_at, phone_number, emp_id, name, date_of_birth, salary, is_active, gender, bio, rating, created_at, phone_number) VALUES (:emp_id, :name, :date_of_birth, :salary, :is_active, :gender, :bio, :rating, :created_at, :phone_number, :emp_id, :name, :date_of_birth, :salary, :is_active, :gender, :bio, :rating, :created_at, :phone_number)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() Employee entity);

    @SqlUpdate("UPDATE employee SET emp_id = :emp_id, name = :name, date_of_birth = :date_of_birth, salary = :salary, is_active = :is_active, gender = :gender, bio = :bio, rating = :rating, created_at = :created_at, phone_number = :phone_number, emp_id = :emp_id, name = :name, date_of_birth = :date_of_birth, salary = :salary, is_active = :is_active, gender = :gender, bio = :bio, rating = :rating, created_at = :created_at, phone_number = :phone_number WHERE emp_id = :emp_id")
    public int update(@BindBean() Employee entity);

    @SqlUpdate("DELETE FROM employee WHERE emp_id = :emp_id")
    public int delete(@Bind("emp_id") Long emp_id);
}
