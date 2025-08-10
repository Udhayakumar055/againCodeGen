package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.CustomerDao;
import com.bsit.codegeneration.entity.Customer;

public class CustomerManagementService {

    private final Jdbi jdbi;

    public CustomerManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createCustomer(Customer entity) {
        return jdbi.inTransaction(Handle handle -> {
            CustomerDao dao = handle.attach(CustomerDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getCustomer(int customerID) {
        return jdbi.withHandle(Handle handle -> {
            CustomerDao dao = handle.attach(CustomerDao.class);
            Customer entity = dao.findById(customerID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("customerID", entity.getCustomerID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllCustomers() {
        return jdbi.withHandle(Handle handle -> {
            CustomerDao dao = handle.attach(CustomerDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateCustomer(int customerID, Customer updatedCustomer) {
        jdbi.useTransaction(Handle handle -> {
            CustomerDao dao = handle.attach(CustomerDao.class);
            dao.update(updatedCustomer);
        });
    }

    public void deleteCustomer(int customerID) {
        jdbi.useTransaction(Handle handle -> {
            CustomerDao dao = handle.attach(CustomerDao.class);
            dao.deleteById(customerID);
        });
    }
}
