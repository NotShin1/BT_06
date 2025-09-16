package vn.ute.iostar.ltweb.Controller;

import vn.ute.iostar.ltweb.Entity.Category;
import vn.ute.iostar.ltweb.Service.CategoryService;
import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/categories")
public class CategoryController extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private CategoryService categoryService;

    @Override
    public void init() {
        EntityManagerFactory emf = (EntityManagerFactory) getServletContext().getAttribute("emf");
        this.categoryService = new CategoryService(emf);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "form": {
                String idStr = req.getParameter("id");
                Category c = (idStr == null || idStr.isEmpty()) ? new Category() : categoryService.get(Long.parseLong(idStr));
                req.setAttribute("category", c);
                req.getRequestDispatcher("/WEB-INF/views/admin/categories/form.jsp").forward(req, resp);
                break;
            }
            case "delete": {
                String idStr = req.getParameter("id");
                if (idStr != null && !idStr.isEmpty()) categoryService.delete(Long.parseLong(idStr));
                resp.sendRedirect(req.getContextPath() + "/admin/categories?action=list");
                break;
            }
            default: {
                String kw = req.getParameter("keyword");
                List<Category> list = (kw != null && !kw.trim().isEmpty()) ? categoryService.search(kw) : categoryService.getAll();
                req.setAttribute("categories", list);
                req.getRequestDispatcher("/WEB-INF/views/admin/categories/list.jsp").forward(req, resp);
                break;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (!"save".equals(action)) { resp.sendRedirect(req.getContextPath()+"/admin/categories?action=list"); return; }

        String idStr = req.getParameter("id");
        Category c = (idStr == null || idStr.isEmpty()) ? new Category() : categoryService.get(Long.parseLong(idStr));
        c.setName(req.getParameter("name"));
        categoryService.save(c);
        resp.sendRedirect(req.getContextPath() + "/admin/categories?action=list");
    }
}
