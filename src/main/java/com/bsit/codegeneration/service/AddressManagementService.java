package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.AddressDao;
import com.bsit.codegeneration.entity.Address;

public class AddressManagementService {

    private final Jdbi jdbi;

    public AddressManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createAddress(Address entity) {
        return jdbi.inTransaction(Handle handle -> {
            AddressDao dao = handle.attach(AddressDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getAddress(int addressID) {
        return jdbi.withHandle(Handle handle -> {
            AddressDao dao = handle.attach(AddressDao.class);
            Address entity = dao.findById(addressID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("addressID", entity.getAddressID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllAddresss() {
        return jdbi.withHandle(Handle handle -> {
            AddressDao dao = handle.attach(AddressDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateAddress(int addressID, Address updatedAddress) {
        jdbi.useTransaction(Handle handle -> {
            AddressDao dao = handle.attach(AddressDao.class);
            dao.update(updatedAddress);
        });
    }

    public void deleteAddress(int addressID) {
        jdbi.useTransaction(Handle handle -> {
            AddressDao dao = handle.attach(AddressDao.class);
            dao.deleteById(addressID);
        });
    }
}
