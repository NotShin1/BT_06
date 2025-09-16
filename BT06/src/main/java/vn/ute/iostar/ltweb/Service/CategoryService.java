package vn.ute.iostar.ltweb.Service;

import vn.ute.iostar.ltweb.Entity.Category;
import vn.ute.iostar.ltweb.Dao.CategoryDao;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class CategoryService {
    private final CategoryDao categoryDao;

    public CategoryService(EntityManagerFactory emf) {
        this.categoryDao = new CategoryDao(emf);
    }

    public Category get(Long id) {
        return categoryDao.findById(id);
    }

    public List<Category> getAll() {
        return categoryDao.findAll();
    }

    public List<Category> search(String keyword) {
        return categoryDao.search(keyword);
    }

    public void save(Category c) {
        categoryDao.save(c);
    }

    public void delete(Long id) {
        categoryDao.delete(id);
    }
}