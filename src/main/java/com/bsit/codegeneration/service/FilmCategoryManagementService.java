package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.FilmCategoryDao;
import com.bsit.codegeneration.entity.FilmCategory;

public class FilmCategoryManagementService {

    private final Jdbi jdbi;

    public FilmCategoryManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public String createFilmCategory(FilmCategory entity) {
        return jdbi.inTransaction(Handle handle -> {
            FilmCategoryDao dao = handle.attach(FilmCategoryDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getFilmCategory(String filmID) {
        return jdbi.withHandle(Handle handle -> {
            FilmCategoryDao dao = handle.attach(FilmCategoryDao.class);
            FilmCategory entity = dao.findById(filmID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("filmID", entity.getFilmID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllFilmCategorys() {
        return jdbi.withHandle(Handle handle -> {
            FilmCategoryDao dao = handle.attach(FilmCategoryDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateFilmCategory(String filmID, FilmCategory updatedFilmCategory) {
        jdbi.useTransaction(Handle handle -> {
            FilmCategoryDao dao = handle.attach(FilmCategoryDao.class);
            dao.update(updatedFilmCategory);
        });
    }

    public void deleteFilmCategory(String filmID) {
        jdbi.useTransaction(Handle handle -> {
            FilmCategoryDao dao = handle.attach(FilmCategoryDao.class);
            dao.deleteById(filmID);
        });
    }
}
