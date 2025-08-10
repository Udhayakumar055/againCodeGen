package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.InventoryDao;
import com.bsit.codegeneration.entity.Inventory;

public class InventoryManagementService {

    private final Jdbi jdbi;

    public InventoryManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createInventory(Inventory entity) {
        return jdbi.inTransaction(Handle handle -> {
            InventoryDao dao = handle.attach(InventoryDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getInventory(int inventoryID) {
        return jdbi.withHandle(Handle handle -> {
            InventoryDao dao = handle.attach(InventoryDao.class);
            Inventory entity = dao.findById(inventoryID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("inventoryID", entity.getInventoryID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllInventorys() {
        return jdbi.withHandle(Handle handle -> {
            InventoryDao dao = handle.attach(InventoryDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateInventory(int inventoryID, Inventory updatedInventory) {
        jdbi.useTransaction(Handle handle -> {
            InventoryDao dao = handle.attach(InventoryDao.class);
            dao.update(updatedInventory);
        });
    }

    public void deleteInventory(int inventoryID) {
        jdbi.useTransaction(Handle handle -> {
            InventoryDao dao = handle.attach(InventoryDao.class);
            dao.deleteById(inventoryID);
        });
    }
}
