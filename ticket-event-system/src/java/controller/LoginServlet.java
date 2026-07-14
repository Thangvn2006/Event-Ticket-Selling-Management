package controller;

import dal.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

/**
 * Authenticates a user and, on success, routes them to the admin dashboard
 * or the customer home page based on their role.
 */
@SuppressWarnings("PMD.AtLeastOneConstructor")
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    /** Role identifier for administrator accounts. */
    private static final int ROLE_ADMIN = 1;

    @Override
    protected void doPost(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        final String u = request.getParameter("username");
        final String p = request.getParameter("password");
        final UserDAO dao = new UserDAO();
        final User user = dao.login(u, p);

        if (user != null) {
            if (!user.isActive()) {
                request.setAttribute("error", "Tài khoản đã bị vô hiệu hóa!");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }
            final HttpSession session = request.getSession();
            session.setAttribute("user", user);
            if (user.getRoleId() == ROLE_ADMIN) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/home");
            }
        } else {
            request.setAttribute("error", "Sai tài khoản hoặc mật khẩu!");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
