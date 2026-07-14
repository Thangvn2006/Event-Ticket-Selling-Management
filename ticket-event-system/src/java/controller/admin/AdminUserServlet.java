package controller.admin;

import dal.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

/**
 * Admin servlet that manages users (listing, editing, creating and toggling status).
 */
@WebServlet(name = "AdminUserServlet", urlPatterns = {"/admin/users"})
public class AdminUserServlet extends HttpServlet {

    /** Action value for toggling a user's active status. */
    private static final String ACTION_TOGGLE = "toggle";
    /** Action value for editing a user. */
    private static final String ACTION_EDIT = "edit";
    /** Redirect target after a user operation. */
    private static final String USERS_REDIRECT = "users";

    /**
     * Creates a new AdminUserServlet.
     */
    @SuppressWarnings("PMD.UnnecessaryConstructor")
    public AdminUserServlet() {
        super();
    }

    /**
     * Handles GET requests for listing, editing and toggling users.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if the forward fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        final UserDAO dao = new UserDAO();
        final String action = request.getParameter("action");

        if (ACTION_TOGGLE.equals(action)) {
            final int id = Integer.parseInt(request.getParameter("id"));
            final boolean active = "1".equals(request.getParameter("active"));
            dao.setUserActive(id, active);
            response.sendRedirect(USERS_REDIRECT);
            return;
        }

        if (ACTION_EDIT.equals(action)) {
            final int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("editingUser", dao.getUserById(id));
        }

        request.setAttribute("users", dao.getAllUsers());
        request.getRequestDispatcher("/admin/user-list.jsp").forward(request, response);
    }

    /**
     * Handles POST requests for creating or updating a user.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if the forward fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        final UserDAO dao = new UserDAO();
        final String action = request.getParameter("action");

        if (ACTION_EDIT.equals(action)) {
            final User u = new User();
            u.setUserId(Integer.parseInt(request.getParameter("id")));
            u.setFullName(request.getParameter("fullName"));
            u.setEmail(request.getParameter("email"));
            u.setRoleId(Integer.parseInt(request.getParameter("roleId")));
            dao.updateUserByAdmin(u);
        } else {
            final User u = new User();
            u.setUsername(request.getParameter("username"));
            u.setPassword(request.getParameter("password"));
            u.setFullName(request.getParameter("fullName"));
            u.setEmail(request.getParameter("email"));
            u.setRoleId(Integer.parseInt(request.getParameter("roleId")));
            dao.addUser(u);
        }

        response.sendRedirect("users");
    }
}
