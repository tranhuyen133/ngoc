package business.dao;

import entity.Category;
import utils.DataConnect;

import java.sql.*;
import java.util.*;

public class CategoryDAO {

    public void add(Category c) throws Exception {
        Connection conn = null;
        try {
            String sql = "INSERT INTO categories(name, description) VALUES(?, ?)";

            conn = DataConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getDescription() != null ? c.getDescription() : "");

            int result = ps.executeUpdate();
            
            if (result == 0) {
                throw new Exception("Không thể thêm danh mục. Vui lòng thử lại!");
            }

            ps.close();
        } catch (SQLException e) {
            throw new Exception("Lỗi database: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public List<Category> getAll() throws Exception {
        List<Category> list = new ArrayList<>();
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM categories ORDER BY id DESC");

            while (rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }

            st.close();
        } catch (SQLException e) {
            throw new Exception("Lỗi database: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return list;
    }

    public Category getById(int id) throws Exception {
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            String sql = "SELECT * FROM categories WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                
                ps.close();
                return c;
            }

            ps.close();
            return null;
        } catch (SQLException e) {
            throw new Exception("Lỗi database: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void update(Category c) throws Exception {
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            String sql = "UPDATE categories SET name = ?, description = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getDescription() != null ? c.getDescription() : "");
            ps.setInt(3, c.getId());

            int result = ps.executeUpdate();
            
            if (result == 0) {
                throw new Exception("Danh mục không tồn tại!");
            }

            ps.close();
        } catch (SQLException e) {
            throw new Exception("Lỗi database: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void delete(int id) throws Exception {
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            String sql = "DELETE FROM categories WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            int result = ps.executeUpdate();
            
            if (result == 0) {
                throw new Exception("Danh mục không tồn tại!");
            }

            ps.close();
        } catch (SQLException e) {
            throw new Exception("Lỗi database: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public List<Category> search(String key) throws Exception {
        List<Category> list = new ArrayList<>();
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            String sql = "SELECT * FROM categories WHERE name LIKE ? ORDER BY id DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + key + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }

            ps.close();
        } catch (SQLException e) {
            throw new Exception("Lỗi database: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return list;
    }
}

