package com.bsit.codegeneration.service;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.Handle;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.bsit.codegeneration.dao.CategoryDao;
import com.bsit.codegeneration.entity.Category;

public class CategoryManagementService {

    private final Jdbi jdbi;

    public CategoryManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createCategory(Category entity) {
        return jdbi.inTransaction(Handle handle -> {
            CategoryDao dao = handle.attach(CategoryDao.class);
            return dao.insert(entity);
        });
    }

    public Map<String, Object> getCategory(int categoryID) {
        return jdbi.withHandle(Handle handle -> {
            CategoryDao dao = handle.attach(CategoryDao.class);
            Category entity = dao.findById(categoryID);
            if (entity == null)
                return null;
            Map<String, Object> result = new HashMap();
            result.put("categoryID", entity.getCategoryID());
            return result;
        });
    }

    public List<Map<String, Object>> getAllCategorys() {
        return jdbi.withHandle(Handle handle -> {
            CategoryDao dao = handle.attach(CategoryDao.class);
            return dao.findAll().stream().collect(java.util.stream.Collectors.toList());
        });
    }

    public void updateCategory(int categoryID, Category updatedCategory) {
        jdbi.useTransaction(Handle handle -> {
            CategoryDao dao = handle.attach(CategoryDao.class);
            dao.update(updatedCategory);
        });
    }

    public void deleteCategory(int categoryID) {
        jdbi.useTransaction(Handle handle -> {
            CategoryDao dao = handle.attach(CategoryDao.class);
            dao.deleteById(categoryID);
        });
    }
}
