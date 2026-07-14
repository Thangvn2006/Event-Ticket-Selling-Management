package controller;

import dal.EventDAO;
import dal.VenueDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Event;

/**
 * Displays the detail page for a single event, including its venue and any
 * error message forwarded from the booking flow.
 */
@SuppressWarnings("PMD.AtLeastOneConstructor")
@WebServlet(name = "EventDetailServlet", urlPatterns = {"/event-detail"})
public class EventDetailServlet extends HttpServlet {
    /** Request parameter value signalling the event has already passed. */
    private static final String ERROR_PAST = "past";

    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try {
            final int id = Integer.parseInt(request.getParameter("id"));
            final EventDAO dao = new EventDAO();
            final Event e = dao.getEventById(id);
            if (e != null) {
                final VenueDAO vdao = new VenueDAO();
                if (ERROR_PAST.equals(request.getParameter("error"))) {
                    request.setAttribute("error", "Sự kiện đã diễn ra rồi, hãy đặt sự kiện khác.");
                }
                request.setAttribute("event", e);
                request.setAttribute("venue", vdao.getVenueById(e.getVenueId()));
                request.getRequestDispatcher("event-detail.jsp").forward(request, response);
            } else {
                response.sendRedirect("home");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("home");
        }
    }
}
