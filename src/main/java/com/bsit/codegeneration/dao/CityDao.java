package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.City;

@RegisterBeanMapper(City.class)
public interface CityDao {

    @SqlUpdate("INSERT INTO city (city_id, city, country_id, last_update) VALUES (:city_id, :city, :country_id, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(City entity) {
    }

    @SqlQuery("SELECT * FROM city WHERE city_id = :id")
    @Bind("id")
    public City findById(int id) {
    }

    @SqlQuery("SELECT * FROM city")
    public List<City> findAll() {
    }

    @SqlUpdate("UPDATE city SET city = :city, country_id = :country_id, last_update = :last_update WHERE city_id = :city_id")
    @BindBean
    public void update(City entity) {
    }

    @SqlUpdate("DELETE FROM city WHERE city_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM city WHERE country_id = :id")
    @Bind("id")
    public List<City> findByCountryId(int id) {
    }

    @SqlQuery("SELECT * FROM address WHERE city_id = :id")
    @Bind("id")
    public List<City> findByCityId(int id) {
    }
}
