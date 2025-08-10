package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.LanguageDao;
import com.bsit.codegeneration.entity.Language;

public class LanguageManagementService {

    private final Jdbi jdbi;

    public LanguageManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createLanguage(Language entity) {
        return jdbi.inTransaction(Handle handle -> {
            LanguageDao dao = handle.attach(LanguageDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getLanguage(int languageID) {
        return jdbi.withHandle(Handle handle -> {
            LanguageDao dao = handle.attach(LanguageDao.class);
            Language entity = dao.findById(languageID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("languageID", entity.getLanguageID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllLanguages() {
        return jdbi.withHandle(Handle handle -> {
            LanguageDao dao = handle.attach(LanguageDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateLanguage(int languageID, Language updatedLanguage) {
        jdbi.useTransaction(Handle handle -> {
            LanguageDao dao = handle.attach(LanguageDao.class);
            dao.update(updatedLanguage);
        });
    }

    public void deleteLanguage(int languageID) {
        jdbi.useTransaction(Handle handle -> {
            LanguageDao dao = handle.attach(LanguageDao.class);
            dao.deleteById(languageID);
        });
    }
}
