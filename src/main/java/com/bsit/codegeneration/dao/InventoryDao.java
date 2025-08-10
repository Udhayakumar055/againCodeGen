package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Inventory;

@RegisterBeanMapper(Inventory.class)
public interface InventoryDao {

    @SqlUpdate("INSERT INTO inventory (inventory_id, film_id, store_id, last_update) VALUES (:inventory_id, :film_id, :store_id, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Inventory entity) {
    }

    @SqlQuery("SELECT * FROM inventory WHERE inventory_id = :id")
    @Bind("id")
    public Inventory findById(int id) {
    }

    @SqlQuery("SELECT * FROM inventory")
    public List<Inventory> findAll() {
    }

    @SqlUpdate("UPDATE inventory SET film_id = :film_id, store_id = :store_id, last_update = :last_update WHERE inventory_id = :inventory_id")
    @BindBean
    public void update(Inventory entity) {
    }

    @SqlUpdate("DELETE FROM inventory WHERE inventory_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM inventory WHERE film_id = :id")
    @Bind("id")
    public List<Inventory> findByFilmId(int id) {
    }

    @SqlQuery("SELECT * FROM inventory WHERE store_id = :id")
    @Bind("id")
    public List<Inventory> findByStoreId(int id) {
    }

    @SqlQuery("SELECT * FROM rental WHERE inventory_id = :id")
    @Bind("id")
    public List<Inventory> findByInventoryId(int id) {
    }
}
