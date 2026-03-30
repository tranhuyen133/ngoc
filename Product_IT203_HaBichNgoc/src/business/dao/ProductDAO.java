package business.dao;

import entity.Product;
import utils.DataConnect;

import java.sql.*;
import java.util.*;

public class ProductDAO {

    public void add(Product p) throws Exception {
        Connection conn = null;

        try {
            String sql = "INSERT INTO products(name, brand, storage, color, price, stock, description, category_id) " +
                        "VALUES(?, ?, ?, ?, ?, ?, ?, ?)";

            conn = DataConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setString(2, p.getBrand() != null ? p.getBrand() : "");
            ps.setString(3, p.getStorage() != null ? p.getStorage() : "");
            ps.setString(4, p.getColor() != null ? p.getColor() : "");
            ps.setDouble(5, p.getPrice());
            ps.setInt(6, p.getStock());
            ps.setString(7, p.getDescription() != null ? p.getDescription() : "");
            ps.setInt(8, p.getCategoryId());

            int result = ps.executeUpdate();
            
            if (result == 0) {
                throw new Exception("Không thể thêm sản phẩm. Vui lòng thử lại!");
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

    public List<Product> getAll() throws Exception {
        List<Product> list = new ArrayList<>();
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products ORDER BY id DESC");

            while (rs.next()) {
                Product p = mapResultSetToProduct(rs);
                list.add(p);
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

    public Product getById(int id) throws Exception {
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            String sql = "SELECT * FROM products WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Product p = mapResultSetToProduct(rs);
                ps.close();
                return p;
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

    public void update(Product p) throws Exception {
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            String sql = "UPDATE products SET name = ?, brand = ?, storage = ?, color = ?, " +
                        "price = ?, stock = ?, description = ?, category_id = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setString(2, p.getBrand() != null ? p.getBrand() : "");
            ps.setString(3, p.getStorage() != null ? p.getStorage() : "");
            ps.setString(4, p.getColor() != null ? p.getColor() : "");
            ps.setDouble(5, p.getPrice());
            ps.setInt(6, p.getStock());
            ps.setString(7, p.getDescription() != null ? p.getDescription() : "");
            ps.setInt(8, p.getCategoryId());
            ps.setInt(9, p.getId());

            int result = ps.executeUpdate();
            
            if (result == 0) {
                throw new Exception("Sản phẩm không tồn tại!");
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
            String sql = "DELETE FROM products WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            int result = ps.executeUpdate();
            
            if (result == 0) {
                throw new Exception("Sản phẩm không tồn tại!");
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

    public List<Product> search(String key) throws Exception {
        List<Product> list = new ArrayList<>();
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            String sql = "SELECT * FROM products WHERE name LIKE ? OR brand LIKE ? ORDER BY id DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            String searchKey = "%" + key + "%";
            ps.setString(1, searchKey);
            ps.setString(2, searchKey);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = mapResultSetToProduct(rs);
                list.add(p);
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

    public List<Product> getByCategory(int categoryId) throws Exception {
        List<Product> list = new ArrayList<>();
        Connection conn = null;

        try {
            conn = DataConnect.getConnection();
            String sql = "SELECT * FROM products WHERE category_id = ? ORDER BY id DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, categoryId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = mapResultSetToProduct(rs);
                list.add(p);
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

    private Product mapResultSetToProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setBrand(rs.getString("brand"));
        p.setStorage(rs.getString("storage"));
        p.setColor(rs.getString("color"));
        p.setPrice(rs.getDouble("price"));
        p.setStock(rs.getInt("stock"));
        p.setDescription(rs.getString("description"));
        p.setCategoryId(rs.getInt("category_id"));
        return p;
    }
}

