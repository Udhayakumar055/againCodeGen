package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Store;

@RegisterBeanMapper(Store.class)
public interface StoreDao {

    @SqlUpdate("INSERT INTO store (store_id, manager_staff_id, address_id, last_update) VALUES (:store_id, :manager_staff_id, :address_id, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Store entity) {
    }

    @SqlQuery("SELECT * FROM store WHERE store_id = :id")
    @Bind("id")
    public Store findById(int id) {
    }

    @SqlQuery("SELECT * FROM store")
    public List<Store> findAll() {
    }

    @SqlUpdate("UPDATE store SET manager_staff_id = :manager_staff_id, address_id = :address_id, last_update = :last_update WHERE store_id = :store_id")
    @BindBean
    public void update(Store entity) {
    }

    @SqlUpdate("DELETE FROM store WHERE store_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM store WHERE address_id = :id")
    @Bind("id")
    public List<Store> findByAddressId(int id) {
    }

    @SqlQuery("SELECT * FROM store WHERE manager_staff_id = :id")
    @Bind("id")
    public List<Store> findByStaffId(int id) {
    }

    @SqlQuery("SELECT * FROM customer WHERE store_id = :id")
    @Bind("id")
    public List<Store> findByStoreId(int id) {
    }
}
