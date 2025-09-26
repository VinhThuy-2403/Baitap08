package vn.iotstar.service;

import vn.iotstar.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface CategoryService {

    // Tìm kiếm + phân trang
    Page<Category> search(String keyword, Pageable pageable);

    // Thêm mới hoặc cập nhật
    Category save(Category c);

    // Lấy tất cả (không phân trang)
    List<Category> findAll();

    // Tìm theo ID
    Optional<Category> findById(Long id);

    // Xoá theo ID
    void deleteById(Long id);

    // Xoá bằng entity
    void delete(Category entity);
}
