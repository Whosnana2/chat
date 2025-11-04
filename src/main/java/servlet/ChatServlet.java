package servlet;

import dao.MessageDAO;
import model.Message;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.*;
import java.sql.Timestamp;
import java.util.List;

@WebServlet("/chat")
@MultipartConfig
public class ChatServlet extends HttpServlet {

    private final MessageDAO messageDAO = new MessageDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer me = (Integer) req.getSession().getAttribute("userId");
        if (me == null) {
            resp.sendRedirect("/login");
            return;
        }

        // AJAX request for messages
        String with = req.getParameter("with");
        if (with != null && req.getHeader("Accept") != null && req.getHeader("Accept").contains("application/json")) {
            List<Message> msgs = messageDAO.getMessages(me, Integer.parseInt(with));
            resp.setContentType("application/json;charset=UTF-8");
            resp.getWriter().print(Message.toJsonList(msgs));
            return;
        }

        // Normal UI load → show chat page
        req.setAttribute("with", with);
        req.getRequestDispatcher("/WEB-INF/views/chat.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        Integer me = (Integer) req.getSession().getAttribute("userId");
        if (me == null) {
            resp.sendRedirect("/login");
            return;
        }

        Integer receiver = Integer.parseInt(req.getParameter("receiver"));
        String text = req.getParameter("text");

        String mediaUrl = null;
        String mediaType = null;

        Part file = null;
        try { file = req.getPart("file"); } catch (IllegalStateException ignore) {}

        if (file != null && file.getSize() > 0) {
            File dir = new File("uploads");
            if (!dir.exists()) dir.mkdirs();

            String name = System.currentTimeMillis() + "_" + file.getSubmittedFileName();
            File saved = new File(dir, name);

            try (InputStream in = file.getInputStream(); OutputStream out = new FileOutputStream(saved)) {
                in.transferTo(out);
            }

            mediaUrl = "/uploads/" + name;

            String t = file.getContentType();
            if (t != null) {
                if (t.startsWith("image")) mediaType = "IMAGE";
                else if (t.startsWith("video")) mediaType = "VIDEO";
                else mediaType = "AUDIO";
            }
        }

        Message m = new Message();
        m.setSenderId(me);
        m.setReceiverId(receiver);
        m.setContent(text);
        m.setMediaUrl(mediaUrl);
        m.setMediaType(mediaType);
        m.setCreatedAt(new Timestamp(System.currentTimeMillis()));

        messageDAO.save(m);
        resp.setStatus(HttpServletResponse.SC_OK);
    }
}
