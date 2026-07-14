package controller;

import dal.BookingDAO;
import dal.EventDAO;
import java.io.IOException;
import java.util.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Booking;
import model.Event;
import model.User;

/**
 * Handles the ticket booking flow: shows the checkout page (GET) and
 * persists a confirmed booking for the logged-in customer (POST).
 */
@SuppressWarnings("PMD.AtLeastOneConstructor")
@WebServlet(name = "BookingServlet", urlPatterns = {"/booking"})
public class BookingServlet extends HttpServlet {
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        try {
            final int eventId = Integer.parseInt(request.getParameter("id"));
            final int quantity = Integer.parseInt(request.getParameter("quantity"));

            final EventDAO edao = new EventDAO();
            final Event e = edao.getEventById(eventId);

            if (e != null) {
                if (e.getEventDate() != null && e.getEventDate().before(new Date())) {
                    response.sendRedirect("event-detail?id=" + eventId + "&error=past");
                    return;
                }
                request.setAttribute("event", e);
                request.setAttribute("quantity", quantity);
                request.setAttribute("total", e.getPrice() * quantity);
                request.getRequestDispatcher("customer/checkout.jsp").forward(request, response);
            } else {
                response.sendRedirect("home");
            }
        } catch (NumberFormatException | ServletException | IOException e) {
            response.sendRedirect("home");
        }
    }

    @Override
    protected void doPost(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        final HttpSession session = request.getSession();
        final User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            final int eventId = Integer.parseInt(request.getParameter("eventId"));
            final int quantity = Integer.parseInt(request.getParameter("quantity"));
            final double total = Double.parseDouble(request.getParameter("total"));

            final EventDAO edao = new EventDAO();
            final Event e = edao.getEventById(eventId);

            final Booking b = new Booking();
            b.setUserId(user.getUserId());
            b.setTotalAmount(total);

            final BookingDAO bdao = new BookingDAO();
            final boolean success = bdao.createBooking(b, eventId, quantity, e.getPrice());

            if (success) {
                response.sendRedirect("customer/success.jsp");
            } else {
                request.setAttribute("error", "Lỗi trong quá trình thanh toán!");
                request.getRequestDispatcher("customer/checkout.jsp").forward(request, response);
            }
        } catch (NumberFormatException | ServletException | IOException ex) {
            response.sendRedirect("home");
        }
    }
}
