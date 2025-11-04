package dao;

import db.ConnectionPool;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public boolean createUser(User u) {
        String sql = "INSERT INTO users (first_name, last_name, login, email, password_hash, avatar_url, is_online) " +
                "VALUES (?, ?, ?, ?, ?, ?, 0)";

        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, u.getFirstName());
            st.setString(2, u.getLastName());
            st.setString(3, u.getLogin());
            st.setString(4, u.getEmail());
            st.setString(5, u.getPasswordHash());
            st.setString(6, u.getAvatarUrl() != null ? u.getAvatarUrl() : "avatars/default.png");

            st.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User findById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, id);
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                return mapUser(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public User getUserByLogin(String login) {
        String sql = "SELECT * FROM users WHERE login = ?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, login);
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                return mapUser(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateUser(User u) {
        String sql = "UPDATE users SET first_name=?, last_name=?, login=?, email=?, avatar_url=? WHERE id=?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, u.getFirstName());
            st.setString(2, u.getLastName());
            st.setString(3, u.getLogin());
            st.setString(4, u.getEmail());
            st.setString(5, u.getAvatarUrl());
            st.setInt(6, u.getId());

            st.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void setOnline(int id, boolean online) {
        String sql = "UPDATE users SET is_online=? WHERE id=?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setBoolean(1, online);
            st.setInt(2, id);
            st.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<User> listAllExcept(int id) {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE id != ? ORDER BY is_online DESC, first_name ASC";

        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, id);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                list.add(mapUser(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private User mapUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setFirstName(rs.getString("first_name"));
        u.setLastName(rs.getString("last_name"));
        u.setLogin(rs.getString("login"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setAvatarUrl(rs.getString("avatar_url"));
        u.setOnline(rs.getBoolean("is_online"));
        return u;
    }
}
