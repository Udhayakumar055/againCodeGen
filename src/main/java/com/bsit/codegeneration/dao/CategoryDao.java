package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import java.util.List;
import java.util.Optional;
import com.bsit.codegeneration.entity.Category;

@RegisterBeanMapper(Category.class)
public interface CategoryDao {

    @SqlUpdate("INSERT INTO category (category_id, name, last_update) VALUES (:category_id, :name, :last_update)")
    @GetGeneratedKeys
    @BindBean
    public int insert(Category entity) {
    }

    @SqlQuery("SELECT * FROM category WHERE category_id = :id")
    @Bind("id")
    public Category findById(int id) {
    }

    @SqlQuery("SELECT * FROM category")
    public List<Category> findAll() {
    }

    @SqlUpdate("UPDATE category SET name = :name, last_update = :last_update WHERE category_id = :category_id")
    @BindBean
    public void update(Category entity) {
    }

    @SqlUpdate("DELETE FROM category WHERE category_id = :id")
    @Bind("id")
    public void deleteById(int id) {
    }

    @SqlQuery("SELECT * FROM film_category WHERE category_id = :id")
    @Bind("id")
    public List<Category> findByCategoryId(int id) {
    }
}
