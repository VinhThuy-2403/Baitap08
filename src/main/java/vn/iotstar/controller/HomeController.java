package vn.iotstar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        // Trả về tên file view (templates/home.html)
        return "home";
    }
    @GetMapping("/categories-ajax")
    public String categoriesAjax() {
        return "categories-ajax"; // trỏ tới file templates/categories-ajax.html
    }
    @GetMapping("/product-ajax")
    public String productsAjax() {
        return "product-ajax";
    }

}
