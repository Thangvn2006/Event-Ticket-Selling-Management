package controller.admin;

import dal.VenueDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Venue;

/**
 * Admin servlet that manages venues (listing, editing, creating and deleting).
 */
@WebServlet(name = "AdminVenueServlet", urlPatterns = {"/admin/venues"})
public class AdminVenueServlet extends HttpServlet {

    /** Action value for deleting a venue. */
    private static final String ACTION_DELETE = "delete";
    /** Action value for editing a venue. */
    private static final String ACTION_EDIT = "edit";
    /** Redirect target after a venue operation. */
    private static final String VENUES_REDIRECT = "venues";

    /**
     * Creates a new AdminVenueServlet.
     */
    @SuppressWarnings("PMD.UnnecessaryConstructor")
    public AdminVenueServlet() {
        super();
    }

    /**
     * Handles GET requests for listing, editing and deleting venues.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if the forward fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        final VenueDAO dao = new VenueDAO();
        final String action = request.getParameter("action");

        if (ACTION_DELETE.equals(action)) {
            final int id = Integer.parseInt(request.getParameter("id"));
            dao.deleteVenue(id);
            response.sendRedirect(VENUES_REDIRECT);
            return;
        }

        if (ACTION_EDIT.equals(action)) {
            final int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("editingVenue", dao.getVenueById(id));
        }

        request.setAttribute("venues", dao.getAllVenues());
        request.getRequestDispatcher("/admin/venue-list.jsp").forward(request, response);
    }

    /**
     * Handles POST requests for creating or updating a venue.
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
        final VenueDAO dao = new VenueDAO();
        final String action = request.getParameter("action");

        final Venue v = new Venue();
        v.setVenueName(request.getParameter("venueName"));
        v.setAddress(request.getParameter("address"));
        v.setCapacity(Integer.parseInt(request.getParameter("capacity")));

        if (ACTION_EDIT.equals(action)) {
            v.setVenueId(Integer.parseInt(request.getParameter("id")));
            dao.updateVenue(v);
        } else {
            dao.addVenue(v);
        }
        response.sendRedirect("venues");
    }
}
