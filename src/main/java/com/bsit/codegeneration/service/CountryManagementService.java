package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.CountryDao;
import com.bsit.codegeneration.entity.Country;

public class CountryManagementService {

    private final Jdbi jdbi;

    public CountryManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createCountry(Country entity) {
        return jdbi.inTransaction(Handle handle -> {
            CountryDao dao = handle.attach(CountryDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getCountry(int countryID) {
        return jdbi.withHandle(Handle handle -> {
            CountryDao dao = handle.attach(CountryDao.class);
            Country entity = dao.findById(countryID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("countryID", entity.getCountryID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllCountrys() {
        return jdbi.withHandle(Handle handle -> {
            CountryDao dao = handle.attach(CountryDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateCountry(int countryID, Country updatedCountry) {
        jdbi.useTransaction(Handle handle -> {
            CountryDao dao = handle.attach(CountryDao.class);
            dao.update(updatedCountry);
        });
    }

    public void deleteCountry(int countryID) {
        jdbi.useTransaction(Handle handle -> {
            CountryDao dao = handle.attach(CountryDao.class);
            dao.deleteById(countryID);
        });
    }
}
