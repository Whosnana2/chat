package dao;

import db.ConnectionPool;
import model.Message;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public boolean save(Message m) {
        String sql = "INSERT INTO messages (sender_id, receiver_id, content, media_url, media_type, created_at, is_read) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, m.getSenderId());
            stmt.setInt(2, m.getReceiverId());
            stmt.setString(3, m.getContent());
            stmt.setString(4, m.getMediaUrl());
            stmt.setString(5, m.getMediaType());
            stmt.setTimestamp(6, m.getCreatedAt());
            stmt.setBoolean(7, false);

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Message> getMessages(int me, int other) {
        List<Message> list = new ArrayList<>();

        String sql = "SELECT * FROM messages " +
                "WHERE (sender_id = ? AND receiver_id = ?) " +
                "   OR (sender_id = ? AND receiver_id = ?) " +
                "ORDER BY created_at ASC";

        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, me);
            stmt.setInt(2, other);
            stmt.setInt(3, other);
            stmt.setInt(4, me);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Message m = new Message();
                m.setId(rs.getInt("id"));
                m.setSenderId(rs.getInt("sender_id"));
                m.setReceiverId(rs.getInt("receiver_id"));
                m.setContent(rs.getString("content"));
                m.setCreatedAt(rs.getTimestamp("created_at"));
                m.setMediaUrl(rs.getString("media_url"));
                m.setMediaType(rs.getString("media_type"));
                m.setRead(rs.getBoolean("is_read"));

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
