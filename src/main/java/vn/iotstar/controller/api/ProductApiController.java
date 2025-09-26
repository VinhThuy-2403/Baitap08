package vn.iotstar.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.service.CategoryService;
import vn.iotstar.service.ProductService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductApiController {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public List<Product> getAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return productService.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestParam String name,
                                    @RequestParam String description,
                                    @RequestParam BigDecimal price,
                                    @RequestParam Long categoryId) {
        Optional<Category> cate = categoryService.findById(categoryId);
        if (cate.isEmpty()) return ResponseEntity.badRequest().body("Category not found");
        Product p = new Product();
        p.setName(name);
        p.setDescription(description);
        p.setPrice(price);
        p.setCategory(cate.get());
        return ResponseEntity.ok(productService.save(p));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestParam String name,
                                    @RequestParam String description,
                                    @RequestParam BigDecimal price,
                                    @RequestParam Long categoryId) {
        Optional<Product> opt = productService.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Optional<Category> cate = categoryService.findById(categoryId);
        if (cate.isEmpty()) return ResponseEntity.badRequest().body("Category not found");
        Product p = opt.get();
        p.setName(name);
        p.setDescription(description);
        p.setPrice(price);
        p.setCategory(cate.get());
        return ResponseEntity.ok(productService.save(p));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (productService.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        productService.deleteById(id);
        return ResponseEntity.ok("Deleted");
    }
}
