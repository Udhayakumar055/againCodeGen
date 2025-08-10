package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.PaymentDao;
import com.bsit.codegeneration.entity.Payment;

public class PaymentManagementService {

    private final Jdbi jdbi;

    public PaymentManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createPayment(Payment entity) {
        return jdbi.inTransaction(Handle handle -> {
            PaymentDao dao = handle.attach(PaymentDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getPayment(int paymentID) {
        return jdbi.withHandle(Handle handle -> {
            PaymentDao dao = handle.attach(PaymentDao.class);
            Payment entity = dao.findById(paymentID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("paymentID", entity.getPaymentID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllPayments() {
        return jdbi.withHandle(Handle handle -> {
            PaymentDao dao = handle.attach(PaymentDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updatePayment(int paymentID, Payment updatedPayment) {
        jdbi.useTransaction(Handle handle -> {
            PaymentDao dao = handle.attach(PaymentDao.class);
            dao.update(updatedPayment);
        });
    }

    public void deletePayment(int paymentID) {
        jdbi.useTransaction(Handle handle -> {
            PaymentDao dao = handle.attach(PaymentDao.class);
            dao.deleteById(paymentID);
        });
    }
}
