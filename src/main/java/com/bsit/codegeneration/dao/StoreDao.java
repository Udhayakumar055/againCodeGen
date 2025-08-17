package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.Store;

public interface StoreDao {

    @SqlUpdate("INSERT INTO store (address_id, manager_staff_id) VALUES (:addressId, :staffId)")
    public void insert(@Bind("addressId") int addressId, @Bind("staffId") int staffId) {
    }

    @SqlQuery("SELECT * FROM store WHERE address_id = :addressId AND manager_staff_id = :staffId")
    public Store findByAddressAndStaff(@Bind("addressId") int addressId, @Bind("staffId") int staffId) {
    }

    @SqlQuery("SELECT * FROM store WHERE address_id = :addressId")
    public List<Store> findByAddressId(@Bind("addressId") int addressId) {
    }

    @SqlQuery("SELECT * FROM store WHERE manager_staff_id = :staffId")
    public List<Store> findByStaffId(@Bind("staffId") int staffId) {
    }

    @SqlUpdate("DELETE FROM store WHERE address_id = :addressId AND manager_staff_id = :staffId")
    public void delete(@Bind("addressId") int addressId, @Bind("staffId") int staffId) {
    }
}
