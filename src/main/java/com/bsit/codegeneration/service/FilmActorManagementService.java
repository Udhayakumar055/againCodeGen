package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.FilmActorDao;
import com.bsit.codegeneration.entity.FilmActor;

public class FilmActorManagementService {

    private final Jdbi jdbi;

    public FilmActorManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public String createFilmActor(FilmActor entity) {
        return jdbi.inTransaction(Handle handle -> {
            FilmActorDao dao = handle.attach(FilmActorDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getFilmActor(String actorID) {
        return jdbi.withHandle(Handle handle -> {
            FilmActorDao dao = handle.attach(FilmActorDao.class);
            FilmActor entity = dao.findById(actorID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("actorID", entity.getActorID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllFilmActors() {
        return jdbi.withHandle(Handle handle -> {
            FilmActorDao dao = handle.attach(FilmActorDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateFilmActor(String actorID, FilmActor updatedFilmActor) {
        jdbi.useTransaction(Handle handle -> {
            FilmActorDao dao = handle.attach(FilmActorDao.class);
            dao.update(updatedFilmActor);
        });
    }

    public void deleteFilmActor(String actorID) {
        jdbi.useTransaction(Handle handle -> {
            FilmActorDao dao = handle.attach(FilmActorDao.class);
            dao.deleteById(actorID);
        });
    }
}
