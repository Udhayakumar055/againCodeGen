package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.FilmDao;
import com.bsit.codegeneration.entity.Film;

public class FilmManagementService {

    private final Jdbi jdbi;

    public FilmManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createFilm(Film entity) {
        return jdbi.inTransaction(Handle handle -> {
            FilmDao dao = handle.attach(FilmDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getFilm(int filmID) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao dao = handle.attach(FilmDao.class);
            Film entity = dao.findById(filmID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("filmID", entity.getFilmID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllFilms() {
        return jdbi.withHandle(Handle handle -> {
            FilmDao dao = handle.attach(FilmDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateFilm(int filmID, Film updatedFilm) {
        jdbi.useTransaction(Handle handle -> {
            FilmDao dao = handle.attach(FilmDao.class);
            dao.update(updatedFilm);
        });
    }

    public void deleteFilm(int filmID) {
        jdbi.useTransaction(Handle handle -> {
            FilmDao dao = handle.attach(FilmDao.class);
            dao.deleteById(filmID);
        });
    }
}
