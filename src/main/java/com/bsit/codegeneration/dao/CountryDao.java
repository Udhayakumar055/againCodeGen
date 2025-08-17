package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import com.bsit.codegeneration.entity.Country;

public interface CountryDao {

    @GetGeneratedKeys
    @SqlUpdate("INSERT INTO country (country) VALUES (:country)")
    public int insert(@Bind("country") String country) {
    }

    @SqlQuery("SELECT * FROM country WHERE country_id = :id")
    public Country findById(@Bind("id") int id) {
    }

    @SqlQuery("SELECT * FROM country")
    public List<Country> findAll() {
    }

    @SqlUpdate("UPDATE country SET country = :country WHERE country_id = :id")
    public void update(@BindBean Country country) {
    }

    @SqlUpdate("DELETE FROM country WHERE country_id = :id")
    public void deleteById(@Bind("id") int id) {
    }
}
