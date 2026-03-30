package business.service;

import business.dao.ProductDAO;
import entity.Product;

import java.util.List;

public class ProductService {

    ProductDAO dao = new ProductDAO();

    public void add(Product p) throws Exception {
        // Kiểm tra tên sản phẩm
        if (p.getName() == null || p.getName().trim().isEmpty()) {
            throw new Exception("Tên sản phẩm không được để trống!");
        }

        if (p.getName().length() < 2 || p.getName().length() > 100) {
            throw new Exception("Tên sản phẩm phải từ 2 đến 100 ký tự!");
        }

        // Kiểm tra giá
        if (p.getPrice() <= 0) {
            throw new Exception("Giá sản phẩm phải lớn hơn 0!");
        }

        if (p.getPrice() > 1_000_000_000) {
            throw new Exception("Giá sản phẩm quá cao (tối đa 1 tỷ đồng)!");
        }

        // Kiểm tra kho
        if (p.getStock() < 0) {
            throw new Exception("Số lượng kho không được âm!");
        }

        if (p.getStock() > 1_000_000) {
            throw new Exception("Số lượng kho quá lớn (tối đa 1 triệu)!");
        }

        // Kiểm tra mô tả
        if (p.getDescription() != null && p.getDescription().length() > 1000) {
            throw new Exception("Mô tả sản phẩm không được vượt quá 1000 ký tự!");
        }

        // Kiểm tra category ID
        if (p.getCategoryId() <= 0) {
            throw new Exception("ID danh mục phải lớn hơn 0!");
        }

        dao.add(p);
    }

    public List<Product> getAll() throws Exception {
        return dao.getAll();
    }

    public Product getById(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("ID sản phẩm phải lớn hơn 0!");
        }
        return dao.getById(id);
    }

    public void update(Product p) throws Exception {
        if (p.getId() <= 0) {
            throw new Exception("ID sản phẩm không hợp lệ!");
        }

        if (p.getName() == null || p.getName().trim().isEmpty()) {
            throw new Exception("Tên sản phẩm không được để trống!");
        }

        if (p.getName().length() < 2 || p.getName().length() > 100) {
            throw new Exception("Tên sản phẩm phải từ 2 đến 100 ký tự!");
        }

        if (p.getPrice() <= 0) {
            throw new Exception("Giá sản phẩm phải lớn hơn 0!");
        }

        if (p.getStock() < 0) {
            throw new Exception("Số lượng kho không được âm!");
        }

        dao.update(p);
    }

    public void delete(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("ID sản phẩm phải lớn hơn 0!");
        }
        dao.delete(id);
    }

    public List<Product> search(String key) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new Exception("Từ khóa tìm kiếm không được để trống!");
        }
        return dao.search(key);
    }

    public void show() throws Exception {
        List<Product> list = getAll();

        if (list.isEmpty()) {
            System.out.println(" Không có sản phẩm nào.");
            return;
        }

        System.out.println("\n========== DANH SÁCH SẢN PHẨM ==========");
        System.out.println(String.format("%-5s | %-25s | %-12s | %-8s | %-8s", 
                "ID", "Tên", "Giá (VND)", "Kho", "Category"));
        System.out.println("-".repeat(75));

        for (Product p : list) {
            System.out.println(String.format("%-5d | %-25s | %,12d | %-8d | %-8d",
                    p.getId(),
                    p.getName().length() > 25 ? p.getName().substring(0, 25) : p.getName(),
                    (long) p.getPrice(),
                    p.getStock(),
                    p.getCategoryId()));
        }

        System.out.println("\n Tổng cộng: " + list.size() + " sản phẩm");
    }

    public void displayDetails(Product p) {
        if (p == null) {
            System.out.println(" Sản phẩm không tồn tại!");
            return;
        }

        System.out.println("\n========== CHI TIẾT SẢN PHẨM ==========");
        System.out.println("ID:          " + p.getId());
        System.out.println("Tên:         " + p.getName());
        System.out.println("Nhãn hiệu:   " + (p.getBrand() != null ? p.getBrand() : "N/A"));
        System.out.println("Dung lượng:  " + (p.getStorage() != null ? p.getStorage() : "N/A"));
        System.out.println("Màu sắc:     " + (p.getColor() != null ? p.getColor() : "N/A"));
        System.out.println("Giá:         " + String.format("%,d VND", (long) p.getPrice()));
        System.out.println("Kho:         " + p.getStock() + " cái");
        System.out.println("Danh mục ID: " + p.getCategoryId());
        System.out.println("Mô tả:       " + (p.getDescription() != null ? p.getDescription() : "N/A"));
        System.out.println("=====================================");
    }
}
