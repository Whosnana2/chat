package dao;

import db.ConnectionPool;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public User findByLoginOrEmail(String loginOrEmail) {
        String sql = "SELECT * FROM users WHERE login = ? OR email = ?";
        try (Connection c = ConnectionPool.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, loginOrEmail);
            ps.setString(2, loginOrEmail);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return map(rs);
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public User findById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection c = ConnectionPool.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void updateUser(User u) {
        String sql = "UPDATE users SET first_name=?, last_name=?, login=?, email=? WHERE id=?";
        try (Connection c = ConnectionPool.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, u.getFirstName());
            ps.setString(2, u.getLastName());
            ps.setString(3, u.getLogin());
            ps.setString(4, u.getEmail());
            ps.setInt(5, u.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean createUser(User u) {
        String sql = "INSERT INTO users(first_name,last_name,login,email,password_hash) VALUES (?,?,?,?,?)";
        try (Connection c = ConnectionPool.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, u.getFirstName());
            ps.setString(2, u.getLastName());
            ps.setString(3, u.getLogin());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getPasswordHash());

            int rows = ps.executeUpdate();
            if (rows == 0) return false;

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                u.setId(keys.getInt(1));
            }
            return true;
        } catch (SQLIntegrityConstraintViolationException dup) {
            return false;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<User> findAllExcept(int currentUserId) {
        String sql = "SELECT id, first_name, last_name, login, email FROM users WHERE id <> ?";
        List<User> list = new ArrayList<>();
        try (Connection c = ConnectionPool.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, currentUserId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setFirstName(rs.getString("first_name"));
                u.setLastName(rs.getString("last_name"));
                u.setLogin(rs.getString("login"));
                u.setEmail(rs.getString("email"));
                list.add(u);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    private User map(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setFirstName(rs.getString("first_name"));
        u.setLastName(rs.getString("last_name"));
        u.setLogin(rs.getString("login"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));
        return u;
    }
}
