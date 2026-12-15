package de.likeherotozero.filter;

import java.io.IOException;

import de.likeherotozero.session.CurrentUser;
import jakarta.inject.Inject;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter("/backend/*")
public class LoginFilter implements Filter {

    @Inject
    private CurrentUser currentUser;

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        if (currentUser.isAngemeldet()) {
            chain.doFilter(request, response);
        } else {
            // Ohne Verbindung kein Zutritt.
            response.sendRedirect(request.getContextPath() + "/login.xhtml");
        }
    }
}