package vn.ute.iostar.ltweb.Dao;

import vn.ute.iostar.ltweb.Entity.Video;
import jakarta.persistence.*;
import java.util.List;

public class VideoDao {
    private final EntityManagerFactory emf;
    public VideoDao(EntityManagerFactory emf) { this.emf = emf; }

    public List<Video> findAll() {
        EntityManager em = emf.createEntityManager();
        List<Video> list = em.createQuery("SELECT v FROM Video v", Video.class).getResultList();
        em.close(); return list;
    }

    public Video findById(Long id) {
        EntityManager em = emf.createEntityManager();
        Video v = em.find(Video.class, id);
        em.close(); return v;
    }

    public void save(Video v) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction(); tx.begin();
        if (v.getId() == null) em.persist(v); else em.merge(v);
        tx.commit(); em.close();
    }

    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction(); tx.begin();
        Video v = em.find(Video.class, id);
        if (v != null) em.remove(v);
        tx.commit(); em.close();
    }

    public List<Video> search(String kw) {
        EntityManager em = emf.createEntityManager();
        List<Video> list = em.createQuery("SELECT v FROM Video v WHERE LOWER(v.title) LIKE LOWER(:kw)", Video.class)
                .setParameter("kw", "%" + kw + "%").getResultList();
        em.close(); return list;
    }
}