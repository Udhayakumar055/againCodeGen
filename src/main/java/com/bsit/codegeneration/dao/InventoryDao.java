package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.Inventory;

public interface InventoryDao {

    @GetGeneratedKeys
    @SqlUpdate("INSERT INTO inventory (film_id, store_id) VALUES (:filmID, :storeID)")
    public int insert(@Bind("filmID") String filmID, @Bind("storeID") String storeID) {
    }

    @SqlQuery("SELECT * FROM inventory WHERE inventory_id = :id")
    public Inventory findById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM inventory")
    public List<Inventory> findAll() {
    }

    @SqlUpdate("UPDATE inventory SET film_id = :filmID, store_id = :storeID WHERE inventory_id = :id")
    public void update(@BindBean Inventory inventory) {
    }

    @SqlUpdate("DELETE FROM inventory WHERE inventory_id = :id")
    public void deleteById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM inventory WHERE film_id = :filmID")
    public List<Inventory> findByFilmId(@Bind("filmID") int filmID) {
    }

    @SqlQuery("SELECT * FROM inventory WHERE store_id = :storeID")
    public List<Inventory> findByStoreId(@Bind("storeID") int storeID) {
    }
}
