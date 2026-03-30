package business.service;

import business.dao.CategoryDAO;
import entity.Category;

import java.util.List;

public class CategoryService {

    CategoryDAO dao = new CategoryDAO();

    public void add(Category c) throws Exception {
        dao.add(c);
    }

    public void show() throws Exception {
        List<Category> list = dao.getAll();

        for (Category c : list) {
            System.out.println(c.getId() + " - " + c.getName());
        }
    }

    /**
     * Lấy danh mục theo ID
     * @param id ID của danh mục
     * @return Đối tượng Category hoặc null nếu không tìm thấy
     * @throws Exception Nếu có lỗi database
     */
    public Category getById(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("ID danh mục phải lớn hơn 0!");
        }
        return dao.getById(id);
    }

    /**
     * Cập nhật danh mục
     * @param c Đối tượng Category chứa thông tin cập nhật
     * @throws Exception Nếu dữ liệu không hợp lệ hoặc có lỗi database
     */
    public void update(Category c) throws Exception {
        if (c.getId() <= 0) {
            throw new Exception("ID danh mục không hợp lệ!");
        }

        if (c.getName() == null || c.getName().trim().isEmpty()) {
            throw new Exception("Tên danh mục không được để trống!");
        }

        if (c.getName().length() < 2 || c.getName().length() > 100) {
            throw new Exception("Tên danh mục phải từ 2 đến 100 ký tự!");
        }

        dao.update(c);
    }

    /**
     * Xóa danh mục theo ID
     * @param id ID của danh mục cần xóa
     * @throws Exception Nếu có lỗi database
     */
    public void delete(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("ID danh mục phải lớn hơn 0!");
        }
        dao.delete(id);
    }
}
