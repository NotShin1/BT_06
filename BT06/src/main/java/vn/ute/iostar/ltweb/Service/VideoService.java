package vn.ute.iostar.ltweb.Service;


import vn.ute.iostar.ltweb.Entity.Video;
import vn.ute.iostar.ltweb.Dao.VideoDao;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class VideoService {
    private final VideoDao videoDao;

    public VideoService(EntityManagerFactory emf) {
        this.videoDao = new VideoDao(emf);
    }

    public Video get(Long id) {
        return videoDao.findById(id);
    }

    public List<Video> getAll() {
        return videoDao.findAll();
    }

    public List<Video> search(String keyword) {
        return videoDao.search(keyword);
    }

    public void save(Video v) {
        videoDao.save(v);
    }

    public void delete(Long id) {
        videoDao.delete(id);
    }
}