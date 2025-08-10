package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.StaffDao;
import com.bsit.codegeneration.entity.Staff;

public class StaffManagementService {

    private final Jdbi jdbi;

    public StaffManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createStaff(Staff entity) {
        return jdbi.inTransaction(Handle handle -> {
            StaffDao dao = handle.attach(StaffDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getStaff(int staffID) {
        return jdbi.withHandle(Handle handle -> {
            StaffDao dao = handle.attach(StaffDao.class);
            Staff entity = dao.findById(staffID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("staffID", entity.getStaffID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllStaffs() {
        return jdbi.withHandle(Handle handle -> {
            StaffDao dao = handle.attach(StaffDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateStaff(int staffID, Staff updatedStaff) {
        jdbi.useTransaction(Handle handle -> {
            StaffDao dao = handle.attach(StaffDao.class);
            dao.update(updatedStaff);
        });
    }

    public void deleteStaff(int staffID) {
        jdbi.useTransaction(Handle handle -> {
            StaffDao dao = handle.attach(StaffDao.class);
            dao.deleteById(staffID);
        });
    }
}
