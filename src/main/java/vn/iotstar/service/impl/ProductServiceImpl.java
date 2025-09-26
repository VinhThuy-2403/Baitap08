package vn.iotstar.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.iotstar.entity.Product;
import vn.iotstar.repository.ProductRepository;
import vn.iotstar.service.ProductService;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repo;

    @Override
    public Page<Product> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return repo.findAll(pageable);
        }
        return repo.findByNameContainingIgnoreCase(keyword.trim(), pageable);
    }

    @Override
    public List<Product> findAll() { return repo.findAll(); }

    @Override
    public Optional<Product> findById(Long id) { return repo.findById(id); }

    @Override
    public Product save(Product p) { return repo.save(p); }

    @Override
    public void deleteById(Long id) { repo.deleteById(id); }
}
