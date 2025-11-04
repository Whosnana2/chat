package servlet;

import dao.UserDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UsersServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = (Integer) req.getSession().getAttribute("userId");
        if (id == null) { resp.sendRedirect("login"); return; }

        List<User> users = userDAO.listAllExcept(id);
        req.setAttribute("users", users);

        req.getRequestDispatcher("/WEB-INF/views/users.jsp").forward(req, resp);
    }
}
