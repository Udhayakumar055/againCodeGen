package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Language;

@RegisterBeanMapper(Language.class)
public interface LanguageDao {

    @SqlUpdate("INSERT INTO language (language_id, name, last_update) VALUES (:language_id, :name, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Language entity) {
    }

    @SqlQuery("SELECT * FROM language WHERE language_id = :id")
    @Bind("id")
    public Language findById(int id) {
    }

    @SqlQuery("SELECT * FROM language")
    public List<Language> findAll() {
    }

    @SqlUpdate("UPDATE language SET name = :name, last_update = :last_update WHERE language_id = :language_id")
    @BindBean
    public void update(Language entity) {
    }

    @SqlUpdate("DELETE FROM language WHERE language_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM film WHERE language_id = :id")
    @Bind("id")
    public List<Language> findByLanguageId(int id) {
    }
}
