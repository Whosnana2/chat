package servlet;

import dao.UserDAO;
import model.User;
import security.PasswordUtil;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String loginOrEmail = req.getParameter("loginOrEmail");
        String password = req.getParameter("password");

        User u = userDAO.findByLoginOrEmail(loginOrEmail);
        if (u == null || !PasswordUtil.check(password, u.getPasswordHash())) {
            req.setAttribute("error", "Wrong credentials");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        HttpSession session = req.getSession();
        session.setAttribute("userId", u.getId());
        resp.sendRedirect(req.getContextPath() + "/users");
    }
}
