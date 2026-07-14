package controller.admin;

import dal.BookingDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Admin servlet that lists all bookings for administrators.
 */
@WebServlet(name = "AdminBookingServlet", urlPatterns = {"/admin/bookings"})
public class AdminBookingServlet extends HttpServlet {

    /**
     * Creates a new AdminBookingServlet.
     */
    @SuppressWarnings("PMD.UnnecessaryConstructor")
    public AdminBookingServlet() {
        super();
    }

    /**
     * Handles GET requests by loading all bookings and forwarding to the list view.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if the forward fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        final BookingDAO dao = new BookingDAO();
        request.setAttribute("bookings", dao.getAllBookings());
        request.getRequestDispatcher("/admin/booking-list.jsp").forward(request, response);
    }
}
