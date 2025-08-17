package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.City;

public interface CityDao {

    @GetGeneratedKeys
    @SqlUpdate("INSERT INTO city (city, country_id) VALUES (:city, :countryID)")
    public int insert(@Bind("city") String city, @Bind("countryID") String countryID) {
    }

    @SqlQuery("SELECT * FROM city WHERE city_id = :id")
    public City findById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM city")
    public List<City> findAll() {
    }

    @SqlUpdate("UPDATE city SET city = :city, country_id = :countryID WHERE city_id = :id")
    public void update(@BindBean City city) {
    }

    @SqlUpdate("DELETE FROM city WHERE city_id = :id")
    public void deleteById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM city WHERE country_id = :countryID")
    public List<City> findByCountryId(@Bind("countryID") int countryID) {
    }
}
