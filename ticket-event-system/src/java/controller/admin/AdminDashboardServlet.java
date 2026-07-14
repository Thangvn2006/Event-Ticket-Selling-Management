package controller.admin;

import dal.BookingDAO;
import dal.EventDAO;
import dal.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Admin servlet that renders the dashboard with summary statistics.
 */
@WebServlet(name = "AdminDashboardServlet", urlPatterns = {"/admin/dashboard"})
public class AdminDashboardServlet extends HttpServlet {

    /**
     * Creates a new AdminDashboardServlet.
     */
    @SuppressWarnings("PMD.UnnecessaryConstructor")
    public AdminDashboardServlet() {
        super();
    }

    /**
     * Handles GET requests by loading dashboard statistics and forwarding to the view.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if the forward fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        final UserDAO udao = new UserDAO();
        final EventDAO edao = new EventDAO();
        final BookingDAO bdao = new BookingDAO();
        
        request.setAttribute("totalUsers", udao.getTotalUsers());
        request.setAttribute("totalEvents", edao.getTotalEvents());
        request.setAttribute("totalBookings", bdao.getTotalBookings());
        request.setAttribute("recentBookings", bdao.getRecentBookings(5));
        
        request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
    }
}
