package vn.ute.iostar.ltweb.Service;

import vn.ute.iostar.ltweb.Entity.User;
import vn.ute.iostar.ltweb.Dao.UserDao;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class UserService {
    private final UserDao userDao;

    public UserService(EntityManagerFactory emf) {
        this.userDao = new UserDao(emf);
    }

    public User login(String username, String password) {
        User u = userDao.findByUsername(username);
        if (u != null && u.getPassword().equals(password)) {
            return u;
        }
        return null;
    }

    public User get(Long id) {
        return userDao.findById(id);
    }

    public List<User> getAll() {
        return userDao.findAll();
    }


    public List<User> search(String keyword) {
        return userDao.search(keyword);
    }

    public void save(User u) {
        userDao.save(u);
    }

    public void delete(Long id) {
        userDao.delete(id);
    }
}