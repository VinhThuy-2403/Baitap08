package vn.iotstar.service;

import vn.iotstar.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    Page<Product> search(String keyword, Pageable pageable);
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Product save(Product p);
    void deleteById(Long id);
}
