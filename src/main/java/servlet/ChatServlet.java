package servlet;

import dao.MessageDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import model.Message;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {

    private final MessageDAO messageDAO = new MessageDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int currentId = (int) req.getSession().getAttribute("userId");
        int otherId = Integer.parseInt(req.getParameter("with"));

        List<Message> conv = messageDAO.getConversation(currentId, otherId);

        resp.setContentType("application/json; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.print("[");
        for (int i = 0; i < conv.size(); i++) {
            Message m = conv.get(i);
            out.print("{");
            out.printf("\"id\":%d,", m.getId());
            out.printf("\"from\":%d,", m.getSenderId());
            out.printf("\"to\":%d,", m.getReceiverId());
            out.printf("\"text\":\"%s\",", escape(m.getContent()));
            out.printf("\"time\":\"%s\"", m.getCreatedAt());
            out.print("}");
            if (i < conv.size() - 1) out.print(",");
        }
        out.print("]");
        out.flush();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int currentId = (int) req.getSession().getAttribute("userId");
        int receiverId = Integer.parseInt(req.getParameter("receiverId"));
        String content = req.getParameter("content");

        if (content != null && !content.isBlank()) {
            messageDAO.saveMessage(currentId, receiverId, content.trim());
        }

        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    private String escape(String s) {
        return s.replace("\"","\\\"").replace("\n","\\n");
    }
}
