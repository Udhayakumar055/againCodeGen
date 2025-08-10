package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Actor;

@RegisterBeanMapper(Actor.class)
public interface ActorDao {

    @SqlUpdate("INSERT INTO actor (actor_id, first_name, last_name, last_update) VALUES (:actor_id, :first_name, :last_name, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Actor entity) {
    }

    @SqlQuery("SELECT * FROM actor WHERE actor_id = :id")
    @Bind("id")
    public Actor findById(int id) {
    }

    @SqlQuery("SELECT * FROM actor")
    public List<Actor> findAll() {
    }

    @SqlUpdate("UPDATE actor SET first_name = :first_name, last_name = :last_name, last_update = :last_update WHERE actor_id = :actor_id")
    @BindBean
    public void update(Actor entity) {
    }

    @SqlUpdate("DELETE FROM actor WHERE actor_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM film_actor WHERE actor_id = :id")
    @Bind("id")
    public List<Actor> findByActorId(int id) {
    }
}
