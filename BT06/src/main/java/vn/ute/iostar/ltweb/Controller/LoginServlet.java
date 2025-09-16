package vn.ute.iostar.ltweb.Controller;


import vn.ute.iostar.ltweb.Entity.User;
import vn.ute.iostar.ltweb.Dao.UserDao;

import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
@WebServlet("/login")


public class LoginServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private UserDao userDao;

    @Override
    public void init() {
        EntityManagerFactory emf = (EntityManagerFactory) getServletContext().getAttribute("emf");
        userDao = new UserDao(emf);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        User u = userDao.findByUsername(username);
        if (u != null && u.getPassword().equals(password)) {
            req.getSession().setAttribute("user", u);
            if ("ADMIN".equalsIgnoreCase(u.getRole())) resp.sendRedirect(req.getContextPath() + "/admin/users");
            else resp.sendRedirect(req.getContextPath() + "/videos");
            return;
        }
        req.setAttribute("error", "Invalid username or password");
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }
}
