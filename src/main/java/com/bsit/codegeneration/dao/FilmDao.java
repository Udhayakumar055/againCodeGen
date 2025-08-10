package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Film;

@RegisterBeanMapper(Film.class)
public interface FilmDao {

    @SqlUpdate("INSERT INTO film (film_id, title, description, release_year, language_id, original_language_id, rental_duration, rental_rate, length, replacement_cost, rating, special_features, last_update) VALUES (:film_id, :title, :description, :release_year, :language_id, :original_language_id, :rental_duration, :rental_rate, :length, :replacement_cost, :rating, :special_features, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Film entity) {
    }

    @SqlQuery("SELECT * FROM film WHERE film_id = :id")
    @Bind("id")
    public Film findById(int id) {
    }

    @SqlQuery("SELECT * FROM film")
    public List<Film> findAll() {
    }

    @SqlUpdate("UPDATE film SET title = :title, description = :description, release_year = :release_year, language_id = :language_id, original_language_id = :original_language_id, rental_duration = :rental_duration, rental_rate = :rental_rate, length = :length, replacement_cost = :replacement_cost, rating = :rating, special_features = :special_features, last_update = :last_update WHERE film_id = :film_id")
    @BindBean
    public void update(Film entity) {
    }

    @SqlUpdate("DELETE FROM film WHERE film_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM film WHERE language_id = :id")
    @Bind("id")
    public List<Film> findByLanguageId(int id) {
    }

    @SqlQuery("SELECT * FROM film_actor WHERE film_id = :id")
    @Bind("id")
    public List<Film> findByFilmId(int id) {
    }
}
