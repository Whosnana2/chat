package servlet;

import dao.UserDAO;
import model.User;
import security.PasswordUtil;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String firstName = req.getParameter("firstName");
        String lastName  = req.getParameter("lastName");
        String login     = req.getParameter("login");
        String email     = req.getParameter("email");
        String pass1     = req.getParameter("password");
        String pass2     = req.getParameter("passwordRepeat");

        if (firstName == null || lastName == null || login == null ||
                email == null || pass1 == null || !pass1.equals(pass2) ||
                firstName.isBlank() || lastName.isBlank() || login.isBlank() || email.isBlank()) {

            req.setAttribute("error", "Invalid data or passwords don't match");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        User u = new User();
        u.setFirstName(firstName);
        u.setLastName(lastName);
        u.setLogin(login);
        u.setEmail(email);
        u.setPasswordHash(PasswordUtil.hash(pass1));

        boolean ok = userDAO.createUser(u);
        if (!ok) {
            req.setAttribute("error", "Login or email already exists");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        // авто-логін після реєстрації
        HttpSession session = req.getSession();
        session.setAttribute("userId", u.getId());
        resp.sendRedirect(req.getContextPath() + "/users");
    }
}
