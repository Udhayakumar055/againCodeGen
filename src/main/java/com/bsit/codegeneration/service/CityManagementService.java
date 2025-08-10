package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.CityDao;
import com.bsit.codegeneration.entity.City;

public class CityManagementService {

    private final Jdbi jdbi;

    public CityManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createCity(City entity) {
        return jdbi.inTransaction(Handle handle -> {
            CityDao dao = handle.attach(CityDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getCity(int cityID) {
        return jdbi.withHandle(Handle handle -> {
            CityDao dao = handle.attach(CityDao.class);
            City entity = dao.findById(cityID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("cityID", entity.getCityID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllCitys() {
        return jdbi.withHandle(Handle handle -> {
            CityDao dao = handle.attach(CityDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateCity(int cityID, City updatedCity) {
        jdbi.useTransaction(Handle handle -> {
            CityDao dao = handle.attach(CityDao.class);
            dao.update(updatedCity);
        });
    }

    public void deleteCity(int cityID) {
        jdbi.useTransaction(Handle handle -> {
            CityDao dao = handle.attach(CityDao.class);
            dao.deleteById(cityID);
        });
    }
}
