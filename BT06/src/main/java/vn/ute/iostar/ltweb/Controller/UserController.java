package vn.ute.iostar.ltweb.Controller;

import vn.ute.iostar.ltweb.Entity.User;
import vn.ute.iostar.ltweb.Service.UserService;
import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/users")
public class UserController extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private UserService userService;

    @Override
    public void init() {
        EntityManagerFactory emf = (EntityManagerFactory) getServletContext().getAttribute("emf");
        this.userService = new UserService(emf);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "form": {
                String idStr = req.getParameter("id");
                User u = (idStr == null || idStr.isEmpty()) ? new User() : userService.get(Long.parseLong(idStr));
                req.setAttribute("user", u);
                req.getRequestDispatcher("/WEB-INF/views/admin/users/form.jsp").forward(req, resp);
                break;
            }
            case "delete": {
                String idStr = req.getParameter("id");
                if (idStr != null && !idStr.isEmpty()) {
                    userService.delete(Long.parseLong(idStr));
                }
                resp.sendRedirect(req.getContextPath() + "/admin/users?action=list");
                break;
            }
            default: { // list
                String kw = req.getParameter("keyword");
                List<User> list = (kw != null && !kw.trim().isEmpty()) ? userService.search(kw) : userService.getAll();
                req.setAttribute("users", list);
                req.getRequestDispatcher("/WEB-INF/views/admin/users/list.jsp").forward(req, resp);
                break;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (!"save".equals(action)) {
            resp.sendRedirect(req.getContextPath() + "/admin/users?action=list");
            return;
        }

        String idStr = req.getParameter("id");
        User u = (idStr == null || idStr.isEmpty()) ? new User() : userService.get(Long.parseLong(idStr));

        u.setUsername(req.getParameter("username"));
        u.setPassword(req.getParameter("password"));
        u.setRole(req.getParameter("role"));

        userService.save(u);
        resp.sendRedirect(req.getContextPath() + "/admin/users?action=list");
    }
}
