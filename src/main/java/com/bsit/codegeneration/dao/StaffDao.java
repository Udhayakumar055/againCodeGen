package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Staff;

@RegisterBeanMapper(Staff.class)
public interface StaffDao {

    @SqlUpdate("INSERT INTO staff (staff_id, first_name, last_name, address_id, picture, email, store_id, active, username, password, last_update) VALUES (:staff_id, :first_name, :last_name, :address_id, :picture, :email, :store_id, :active, :username, :password, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Staff entity) {
    }

    @SqlQuery("SELECT * FROM staff WHERE staff_id = :id")
    @Bind("id")
    public Staff findById(int id) {
    }

    @SqlQuery("SELECT * FROM staff")
    public List<Staff> findAll() {
    }

    @SqlUpdate("UPDATE staff SET first_name = :first_name, last_name = :last_name, address_id = :address_id, picture = :picture, email = :email, store_id = :store_id, active = :active, username = :username, password = :password, last_update = :last_update WHERE staff_id = :staff_id")
    @BindBean
    public void update(Staff entity) {
    }

    @SqlUpdate("DELETE FROM staff WHERE staff_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM staff WHERE address_id = :id")
    @Bind("id")
    public List<Staff> findByAddressId(int id) {
    }

    @SqlQuery("SELECT * FROM staff WHERE store_id = :id")
    @Bind("id")
    public List<Staff> findByStoreId(int id) {
    }

    @SqlQuery("SELECT * FROM payment WHERE staff_id = :id")
    @Bind("id")
    public List<Staff> findByStaffId(int id) {
    }
}
