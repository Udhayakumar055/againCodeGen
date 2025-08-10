package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.StoreDao;
import com.bsit.codegeneration.entity.Store;

public class StoreManagementService {

    private final Jdbi jdbi;

    public StoreManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createStore(Store entity) {
        return jdbi.inTransaction(Handle handle -> {
            StoreDao dao = handle.attach(StoreDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getStore(int storeID) {
        return jdbi.withHandle(Handle handle -> {
            StoreDao dao = handle.attach(StoreDao.class);
            Store entity = dao.findById(storeID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("storeID", entity.getStoreID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllStores() {
        return jdbi.withHandle(Handle handle -> {
            StoreDao dao = handle.attach(StoreDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateStore(int storeID, Store updatedStore) {
        jdbi.useTransaction(Handle handle -> {
            StoreDao dao = handle.attach(StoreDao.class);
            dao.update(updatedStore);
        });
    }

    public void deleteStore(int storeID) {
        jdbi.useTransaction(Handle handle -> {
            StoreDao dao = handle.attach(StoreDao.class);
            dao.deleteById(storeID);
        });
    }
}
