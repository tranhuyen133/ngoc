package business.dao;

import entity.User;
import utils.DataConnect;

import java.sql.*;

public class UserDAO {

    public void register(User u) throws Exception {
        Connection conn = DataConnect.getConnection();

        String check = "SELECT * FROM users WHERE email=?";
        PreparedStatement cps = conn.prepareStatement(check);
        cps.setString(1, u.getEmail());

        ResultSet rs = cps.executeQuery();

        if (rs.next()) {
            System.out.println("Email đã tồn tại!");
            return;
        }

        String sql = "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, u.getName());
        ps.setString(2, u.getEmail());
        ps.setString(3, u.getPassword());
        ps.setString(4, "CUSTOMER");

        ps.executeUpdate();
        conn.close();

        System.out.println("Đăng ký thành công!");
    }

    public User login(String email, String pass) throws Exception {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        Connection conn = DataConnect.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, email);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            User u = new User();
            u.setName(rs.getString("name"));
            u.setEmail(rs.getString("email"));
            u.setRole(rs.getString("role"));
            return u;
        }

        return null;
    }
}

