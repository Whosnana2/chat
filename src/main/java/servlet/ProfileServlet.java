package servlet;

import dao.UserDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet("/profile")
@MultipartConfig
public class ProfileServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = (Integer) req.getSession().getAttribute("userId");
        if (id == null) { resp.sendRedirect("login"); return; }

        User u = userDAO.findById(id);
        req.setAttribute("user", u);

        req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = (Integer) req.getSession().getAttribute("userId");
        if (id == null) { resp.sendRedirect("login"); return; }

        User u = userDAO.findById(id);
        u.setFirstName(req.getParameter("firstName"));
        u.setLastName(req.getParameter("lastName"));
        u.setLogin(req.getParameter("login"));
        u.setEmail(req.getParameter("email"));

        // Handle avatar upload
        Part avatarPart = null;
        try { avatarPart = req.getPart("avatar"); } catch (Exception ignored) {}

        if (avatarPart != null && avatarPart.getSize() > 0) {

            File uploadDir = new File("uploads/avatars");
            if (!uploadDir.exists()) uploadDir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + avatarPart.getSubmittedFileName();
            File avatarFile = new File(uploadDir, fileName);

            try (InputStream in = avatarPart.getInputStream();
                 FileOutputStream out = new FileOutputStream(avatarFile)) {
                in.transferTo(out);
            }

            // Set new avatar URL path
            u.setAvatarUrl("/uploads/avatars/" + fileName);
        }

        userDAO.updateUser(u);
        resp.sendRedirect("profile");
    }
}
