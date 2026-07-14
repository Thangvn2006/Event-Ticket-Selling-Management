package controller.admin;

import dal.CategoryDAO;
import dal.EventDAO;
import dal.VenueDAO;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Event;

/**
 * Admin servlet that manages events (listing, add/edit forms, create, update and delete).
 */
@WebServlet(name = "AdminEventServlet", urlPatterns = {"/admin/events"})
public class AdminEventServlet extends HttpServlet {

    /** Action value for adding an event. */
    private static final String ACTION_ADD = "add";
    /** Action value for editing an event. */
    private static final String ACTION_EDIT = "edit";
    /** Action value for deleting an event. */
    private static final String ACTION_DELETE = "delete";
    /** Redirect target after an event operation. */
    private static final String EVENTS = "events";

    /**
     * Creates a new AdminEventServlet.
     */
    @SuppressWarnings("PMD.UnnecessaryConstructor")
    public AdminEventServlet() {
        super();
    }

    /**
     * Handles GET requests for listing events and rendering add/edit forms or deleting.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if the forward fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        final String action = request.getParameter("action");
        final EventDAO edao = new EventDAO();
        final CategoryDAO cdao = new CategoryDAO();
        final VenueDAO vdao = new VenueDAO();

        if (action == null) {
            request.setAttribute(EVENTS, edao.getAllEvents());
            request.getRequestDispatcher("/admin/event-list.jsp").forward(request, response);
        } else if (ACTION_ADD.equals(action)) {
            request.setAttribute("categories", cdao.getAllCategories());
            request.setAttribute("venues", vdao.getAllVenues());
            request.getRequestDispatcher("/admin/event-form.jsp").forward(request, response);
        } else if (ACTION_EDIT.equals(action)) {
            final int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("event", edao.getEventById(id));
            request.setAttribute("categories", cdao.getAllCategories());
            request.setAttribute("venues", vdao.getAllVenues());
            request.getRequestDispatcher("/admin/event-form.jsp").forward(request, response);
        } else if (ACTION_DELETE.equals(action)) {
            final int id = Integer.parseInt(request.getParameter("id"));
            edao.deleteEvent(id);
            response.sendRedirect(EVENTS);
        }
    }

    /**
     * Handles POST requests for creating or updating an event.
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
        final String action = request.getParameter("action");
        final EventDAO edao = new EventDAO();

        try {
            final String title = request.getParameter("title");
            final String desc = request.getParameter("description");
            final String dateStr = request.getParameter("eventDate"); // yyyy-MM-dd'T'HH:mm
            final double price = Double.parseDouble(request.getParameter("price"));
            final int catId = Integer.parseInt(request.getParameter("categoryId"));
            final int venueId = Integer.parseInt(request.getParameter("venueId"));

            final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm", Locale.US);
            final java.util.Date parsedDate = sdf.parse(dateStr);
            final Timestamp timestamp = new Timestamp(parsedDate.getTime());

            final Event e = new Event();
            e.setTitle(title);
            e.setDescription(desc);
            e.setEventDate(timestamp);
            e.setPrice(price);
            e.setCategoryId(catId);
            e.setVenueId(venueId);

            if (ACTION_ADD.equals(action)) {
                edao.addEvent(e);
            } else if (ACTION_EDIT.equals(action)) {
                final int id = Integer.parseInt(request.getParameter("id"));
                e.setEventId(id);
                edao.updateEvent(e);
            }
            response.sendRedirect(EVENTS);
        } catch (ParseException | NumberFormatException ex) {
            response.sendRedirect(EVENTS);
        }
    }
}
