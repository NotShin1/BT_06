package vn.ute.iostar.ltweb.Controller;

import vn.ute.iostar.ltweb.Entity.Video;
import vn.ute.iostar.ltweb.Entity.Category;
import vn.ute.iostar.ltweb.Service.VideoService;
import vn.ute.iostar.ltweb.Service.CategoryService;
import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/videos")
public class VideoController extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private VideoService videoService;
    private CategoryService categoryService;

    @Override
    public void init() {
        EntityManagerFactory emf = (EntityManagerFactory) getServletContext().getAttribute("emf");
        this.videoService = new VideoService(emf);
        this.categoryService = new CategoryService(emf);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "form": {
                String idStr = req.getParameter("id");
                Video v = (idStr == null || idStr.isEmpty()) ? new Video() : videoService.get(Long.parseLong(idStr));
                List<Category> categories = categoryService.getAll();
                req.setAttribute("video", v);
                req.setAttribute("categories", categories);
                req.getRequestDispatcher("/WEB-INF/views/admin/videos/form.jsp").forward(req, resp);
                break;
            }
            case "delete": {
                String idStr = req.getParameter("id");
                if (idStr != null && !idStr.isEmpty()) videoService.delete(Long.parseLong(idStr));
                resp.sendRedirect(req.getContextPath() + "/admin/videos?action=list");
                break;
            }
            default: {
                String kw = req.getParameter("keyword");
                List<Video> list = (kw != null && !kw.trim().isEmpty()) ? videoService.search(kw) : videoService.getAll();
                req.setAttribute("videos", list);
                req.getRequestDispatcher("/WEB-INF/views/admin/videos/list.jsp").forward(req, resp);
                break;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (!"save".equals(action)) { resp.sendRedirect(req.getContextPath()+"/admin/videos?action=list"); return; }

        String idStr = req.getParameter("id");
        Video v = (idStr == null || idStr.isEmpty()) ? new Video() : videoService.get(Long.parseLong(idStr));
        v.setTitle(req.getParameter("title"));
        v.setUrl(req.getParameter("url"));
        v.setDescription(req.getParameter("description"));

        String catIdStr = req.getParameter("categoryId");
        if (catIdStr != null && !catIdStr.isEmpty()) {
            Category c = categoryService.get(Long.parseLong(catIdStr));
            v.setCategory(c);
        } else {
            v.setCategory(null);
        }

        videoService.save(v);
        resp.sendRedirect(req.getContextPath() + "/admin/videos?action=list");
    }
}
