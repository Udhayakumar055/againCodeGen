package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.FilmActor;

@RegisterBeanMapper(FilmActor.class)
public interface FilmActorDao {

    @SqlUpdate("INSERT INTO film_actor (actor_id, film_id, last_update) VALUES (:actor_id, :film_id, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public String insert(FilmActor entity) {
    }

    @SqlQuery("SELECT * FROM film_actor WHERE actor_id = :id")
    @Bind("id")
    public FilmActor findById(String id) {
    }

    @SqlQuery("SELECT * FROM film_actor")
    public List<FilmActor> findAll() {
    }

    @SqlUpdate("UPDATE film_actor SET film_id = :film_id, last_update = :last_update WHERE actor_id = :actor_id")
    @BindBean
    public void update(FilmActor entity) {
    }

    @SqlUpdate("DELETE FROM film_actor WHERE actor_id = :id")
    @Bind("id")
    public void deleteById(String id) {
    }

    @SqlQuery("SELECT * FROM film_actor WHERE actor_id = :id")
    @Bind("id")
    public List<FilmActor> findByActorId(String id) {
    }

    @SqlQuery("SELECT * FROM film_actor WHERE film_id = :id")
    @Bind("id")
    public List<FilmActor> findByFilmId(String id) {
    }
}
