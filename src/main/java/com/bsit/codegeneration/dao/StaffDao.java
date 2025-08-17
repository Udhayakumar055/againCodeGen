package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.Staff;

public interface StaffDao {

    @GetGeneratedKeys
    @SqlUpdate("INSERT INTO staff (first_name, last_name, address_id, picture, email, store_id, active, username, password) VALUES (:firstName, :lastName, :addressID, :picture, :email, :storeID, :active, :username, :password)")
    public int insert(@BindBean Staff staff) {
    }

    @SqlQuery("SELECT * FROM staff WHERE staff_id = :id")
    public Staff findById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM staff")
    public List<Staff> findAll() {
    }

    @SqlUpdate("UPDATE staff SET first_name = :firstName, last_name = :lastName, address_id = :addressID, picture = :picture, email = :email, store_id = :storeID, active = :active, username = :username, password = :password WHERE staff_id = :id")
    public void update(@BindBean Staff staff) {
    }

    @SqlUpdate("DELETE FROM staff WHERE staff_id = :id")
    public void deleteById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM staff WHERE address_id = :addressID")
    public List<Staff> findByAddressId(@Bind("addressID") int addressID) {
    }

    @SqlQuery("SELECT * FROM staff WHERE store_id = :storeID")
    public List<Staff> findByStoreId(@Bind("storeID") int storeID) {
    }
}
