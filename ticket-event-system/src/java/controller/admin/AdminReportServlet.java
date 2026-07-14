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
 * Admin servlet that renders the reports page with summary statistics.
 */
@WebServlet(name = "AdminReportServlet", urlPatterns = {"/admin/reports"})
public class AdminReportServlet extends HttpServlet {

    /**
     * Creates a new AdminReportServlet.
     */
    @SuppressWarnings("PMD.UnnecessaryConstructor")
    public AdminReportServlet() {
        super();
    }

    /**
     * Handles GET requests by loading report statistics and forwarding to the view.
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
        request.setAttribute("recentBookings", bdao.getRecentBookings(10));

        request.getRequestDispatcher("/admin/report.jsp").forward(request, response);
    }
}
