package filter;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

/**
 * Servlet filter that enforces authentication and admin authorization for all requests.
 */
@WebFilter(filterName = "AuthFilter", urlPatterns = {"/*"})
public class AuthFilter implements Filter {

    /** Role id that identifies an administrator. */
    private static final int ADMIN_ROLE_ID = 1;

    /**
     * Creates a new AuthFilter.
     */
    @SuppressWarnings("PMD.UnnecessaryConstructor")
    public AuthFilter() {
        super();
    }

    /**
     * Initializes the filter.
     *
     * @param filterConfig the filter configuration
     * @throws ServletException if initialization fails
     */
    @Override
    public void init(final FilterConfig filterConfig) throws ServletException {
        // No initialization required.
    }

    /**
     * Applies authentication and authorization rules to each request.
     *
     * @param request  the incoming request
     * @param response the outgoing response
     * @param chain    the filter chain
     * @throws IOException      if an I/O error occurs
     * @throws ServletException if request processing fails
     */
    @Override
    public void doFilter(final ServletRequest request, final ServletResponse response,
            final FilterChain chain) throws IOException, ServletException {
        final HttpServletRequest req = (HttpServletRequest) request;
        final HttpServletResponse res = (HttpServletResponse) response;
        final HttpSession session = req.getSession(false);
        final String uri = req.getRequestURI();

        if (isStaticResource(uri)) {
            chain.doFilter(request, response);
            return;
        }

        final User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (isPublicUrl(uri, req.getContextPath())) {
            handlePublic(req, res, chain, uri, user);
        } else {
            handleProtected(req, res, chain, uri, user);
        }
    }

    /**
     * Handles requests to public URLs.
     *
     * @param req   the HTTP request
     * @param res   the HTTP response
     * @param chain the filter chain
     * @param uri   the request URI
     * @param user  the logged-in user, or null
     * @throws IOException      if an I/O error occurs
     * @throws ServletException if request processing fails
     */
    private void handlePublic(final HttpServletRequest req, final HttpServletResponse res,
            final FilterChain chain, final String uri, final User user)
            throws IOException, ServletException {
        if (user != null && (uri.endsWith("login.jsp") || uri.endsWith("register.jsp"))) {
            res.sendRedirect(req.getContextPath() + "/home");
        } else {
            chain.doFilter(req, res);
        }
    }

    /**
     * Handles requests to protected URLs.
     *
     * @param req   the HTTP request
     * @param res   the HTTP response
     * @param chain the filter chain
     * @param uri   the request URI
     * @param user  the logged-in user, or null
     * @throws IOException      if an I/O error occurs
     * @throws ServletException if request processing fails
     */
    private void handleProtected(final HttpServletRequest req, final HttpServletResponse res,
            final FilterChain chain, final String uri, final User user)
            throws IOException, ServletException {
        if (user == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
        } else if (uri.contains("/admin/") && user.getRoleId() != ADMIN_ROLE_ID) {
            res.sendRedirect(req.getContextPath() + "/home");
        } else {
            chain.doFilter(req, res);
        }
    }

    /**
     * Determines whether the URI points to a static resource.
     *
     * @param uri the request URI
     * @return true if the URI is a static resource
     */
    private boolean isStaticResource(final String uri) {
        return uri.endsWith(".css") || uri.endsWith(".js") || uri.endsWith(".png")
                || uri.endsWith(".jpg") || uri.endsWith(".svg");
    }

    /**
     * Determines whether the URI is publicly accessible without authentication.
     *
     * @param uri         the request URI
     * @param contextPath the application context path
     * @return true if the URI is public
     */
    private boolean isPublicUrl(final String uri, final String contextPath) {
        return uri.endsWith("login.jsp") || uri.endsWith("register.jsp") || uri.endsWith("home")
                || uri.endsWith("login") || uri.endsWith("register") || uri.endsWith("index.html")
                || uri.equals(contextPath + "/");
    }

    @Override
    public void destroy() {
        // No cleanup required.
    }
}
