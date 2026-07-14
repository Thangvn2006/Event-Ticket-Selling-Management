package controller.admin;

import dal.CategoryDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Admin servlet that lists all categories for administrators.
 */
@WebServlet(name = "AdminCategoryServlet", urlPatterns = {"/admin/categories"})
public class AdminCategoryServlet extends HttpServlet {

    /**
     * Creates a new AdminCategoryServlet.
     */
    @SuppressWarnings("PMD.UnnecessaryConstructor")
    public AdminCategoryServlet() {
        super();
    }

    /**
     * Handles GET requests by loading all categories and forwarding to the list view.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if the forward fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        final CategoryDAO dao = new CategoryDAO();
        request.setAttribute("categories", dao.getAllCategories());
        request.getRequestDispatcher("/admin/category-list.jsp").forward(request, response);
    }
    // Simple list for now, can add CRUD if needed.
}
