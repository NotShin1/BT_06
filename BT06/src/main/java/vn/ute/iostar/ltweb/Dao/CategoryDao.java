package vn.ute.iostar.ltweb.Dao;


import vn.ute.iostar.ltweb.Entity.Category;
import jakarta.persistence.*;
import java.util.List;

public class CategoryDao {
    private final EntityManagerFactory emf;
    public CategoryDao(EntityManagerFactory emf) { this.emf = emf; }

    public List<Category> findAll() {
        EntityManager em = emf.createEntityManager();
        List<Category> list = em.createQuery("SELECT c FROM Category c", Category.class).getResultList();
        em.close(); return list;
    }

    public Category findById(Long id) {
        EntityManager em = emf.createEntityManager();
        Category c = em.find(Category.class, id);
        em.close(); return c;
    }

    public void save(Category c) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction(); tx.begin();
        if (c.getId() == null) em.persist(c); else em.merge(c);
        tx.commit(); em.close();
    }

    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction(); tx.begin();
        Category c = em.find(Category.class, id);
        if (c != null) em.remove(c);
        tx.commit(); em.close();
    }

    public List<Category> search(String kw) {
        EntityManager em = emf.createEntityManager();
        List<Category> list = em.createQuery("SELECT c FROM Category c WHERE LOWER(c.name) LIKE LOWER(:kw)", Category.class)
                .setParameter("kw", "%" + kw + "%").getResultList();
        em.close(); return list;
    }
}