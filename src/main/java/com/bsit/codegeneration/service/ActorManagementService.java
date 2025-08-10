package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.ActorDao;
import com.bsit.codegeneration.entity.Actor;

public class ActorManagementService {

    private final Jdbi jdbi;

    public ActorManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createActor(Actor entity) {
        return jdbi.inTransaction(Handle handle -> {
            ActorDao dao = handle.attach(ActorDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getActor(int actorID) {
        return jdbi.withHandle(Handle handle -> {
            ActorDao dao = handle.attach(ActorDao.class);
            Actor entity = dao.findById(actorID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("actorID", entity.getActorID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllActors() {
        return jdbi.withHandle(Handle handle -> {
            ActorDao dao = handle.attach(ActorDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateActor(int actorID, Actor updatedActor) {
        jdbi.useTransaction(Handle handle -> {
            ActorDao dao = handle.attach(ActorDao.class);
            dao.update(updatedActor);
        });
    }

    public void deleteActor(int actorID) {
        jdbi.useTransaction(Handle handle -> {
            ActorDao dao = handle.attach(ActorDao.class);
            dao.deleteById(actorID);
        });
    }
}
