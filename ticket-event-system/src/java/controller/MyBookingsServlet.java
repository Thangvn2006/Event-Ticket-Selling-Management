package controller;

import dal.BookingDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

/**
 * Shows the logged-in customer's bookings: a single booking detail when an
 * id is supplied, otherwise the full list of their bookings.
 */
@SuppressWarnings("PMD.AtLeastOneConstructor")
@WebServlet(name = "MyBookingsServlet", urlPatterns = {"/my-bookings"})
public class MyBookingsServlet extends HttpServlet {
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        final HttpSession session = request.getSession();
        final User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp");
        } else {
            final BookingDAO dao = new BookingDAO();
            final String bookingIdRaw = request.getParameter("id");
            boolean handled = false;

            if (bookingIdRaw != null && !bookingIdRaw.isEmpty()) {
                try {
                    final int bookingId = Integer.parseInt(bookingIdRaw);
                    request.setAttribute("booking", dao.getBookingByIdAndUserId(bookingId, user.getUserId()));
                    request.setAttribute("items", dao.getBookingDetailItems(bookingId, user.getUserId()));
                    request.getRequestDispatcher("customer/booking-detail.jsp").forward(request, response);
                    handled = true;
                } catch (NumberFormatException ex) {
                    response.sendRedirect("my-bookings");
                    handled = true;
                }
            }

            if (!handled) {
                request.setAttribute("bookings", dao.getBookingsByUserId(user.getUserId()));
                request.getRequestDispatcher("customer/my-bookings.jsp").forward(request, response);
            }
        }
    }
}
