package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Country;

@RegisterBeanMapper(Country.class)
public interface CountryDao {

    @SqlUpdate("INSERT INTO country (country_id, country, last_update) VALUES (:country_id, :country, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Country entity) {
    }

    @SqlQuery("SELECT * FROM country WHERE country_id = :id")
    @Bind("id")
    public Country findById(int id) {
    }

    @SqlQuery("SELECT * FROM country")
    public List<Country> findAll() {
    }

    @SqlUpdate("UPDATE country SET country = :country, last_update = :last_update WHERE country_id = :country_id")
    @BindBean
    public void update(Country entity) {
    }

    @SqlUpdate("DELETE FROM country WHERE country_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM city WHERE country_id = :id")
    @Bind("id")
    public List<Country> findByCountryId(int id) {
    }
}
