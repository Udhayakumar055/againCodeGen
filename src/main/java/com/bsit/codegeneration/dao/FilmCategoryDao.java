package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.FilmCategory;

@RegisterBeanMapper(FilmCategory.class)
public interface FilmCategoryDao {

    @SqlUpdate("INSERT INTO film_category (film_id, category_id, last_update) VALUES (:film_id, :category_id, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public String insert(FilmCategory entity) {
    }

    @SqlQuery("SELECT * FROM film_category WHERE film_id = :id")
    @Bind("id")
    public FilmCategory findById(String id) {
    }

    @SqlQuery("SELECT * FROM film_category")
    public List<FilmCategory> findAll() {
    }

    @SqlUpdate("UPDATE film_category SET category_id = :category_id, last_update = :last_update WHERE film_id = :film_id")
    @BindBean
    public void update(FilmCategory entity) {
    }

    @SqlUpdate("DELETE FROM film_category WHERE film_id = :id")
    @Bind("id")
    public void deleteById(String id) {
    }

    @SqlQuery("SELECT * FROM film_category WHERE category_id = :id")
    @Bind("id")
    public List<FilmCategory> findByCategoryId(String id) {
    }

    @SqlQuery("SELECT * FROM film_category WHERE film_id = :id")
    @Bind("id")
    public List<FilmCategory> findByFilmId(String id) {
    }
}
