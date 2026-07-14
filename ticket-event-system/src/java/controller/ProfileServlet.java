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
 * Shows the customer profile page (GET) and persists profile updates (POST).
 */
@SuppressWarnings("PMD.AtLeastOneConstructor")
@WebServlet(name = "ProfileServlet", urlPatterns = {"/profile"})
public class ProfileServlet extends HttpServlet {
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        final HttpSession session = request.getSession();
        final User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.getRequestDispatcher("customer/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        final HttpSession session = request.getSession();
        final User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        final String fullName = request.getParameter("fullName");
        final String email = request.getParameter("email");

        user.setFullName(fullName);
        user.setEmail(email);

        final UserDAO dao = new UserDAO();
        dao.updateUser(user);

        session.setAttribute("user", user);
        request.setAttribute("msg", "Cập nhật thành công!");
        request.getRequestDispatcher("customer/profile.jsp").forward(request, response);
    }
}
