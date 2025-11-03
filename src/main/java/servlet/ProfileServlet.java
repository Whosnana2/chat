package servlet;

import dao.UserDAO;
import model.User;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int uid = (int) req.getSession().getAttribute("userId");
        User u = userDAO.findById(uid);
        req.setAttribute("user", u);
        req.getRequestDispatcher("/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        int uid = (int) req.getSession().getAttribute("userId");
        User u = userDAO.findById(uid);

        u.setFirstName(req.getParameter("firstName"));
        u.setLastName(req.getParameter("lastName"));
        u.setLogin(req.getParameter("login"));
        u.setEmail(req.getParameter("email"));

        userDAO.updateUser(u);

        req.setAttribute("user", u);
        req.setAttribute("msg", "Saved");
        req.getRequestDispatcher("/profile.jsp").forward(req, resp);
    }
}
