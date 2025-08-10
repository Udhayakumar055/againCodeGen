package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.RentalDao;
import com.bsit.codegeneration.entity.Rental;

public class RentalManagementService {

    private final Jdbi jdbi;

    public RentalManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createRental(Rental entity) {
        return jdbi.inTransaction(Handle handle -> {
            RentalDao dao = handle.attach(RentalDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getRental(int rentalID) {
        return jdbi.withHandle(Handle handle -> {
            RentalDao dao = handle.attach(RentalDao.class);
            Rental entity = dao.findById(rentalID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("rentalID", entity.getRentalID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllRentals() {
        return jdbi.withHandle(Handle handle -> {
            RentalDao dao = handle.attach(RentalDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateRental(int rentalID, Rental updatedRental) {
        jdbi.useTransaction(Handle handle -> {
            RentalDao dao = handle.attach(RentalDao.class);
            dao.update(updatedRental);
        });
    }

    public void deleteRental(int rentalID) {
        jdbi.useTransaction(Handle handle -> {
            RentalDao dao = handle.attach(RentalDao.class);
            dao.deleteById(rentalID);
        });
    }
}
