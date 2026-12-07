package vn.iotstar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminAjaxController {

    @GetMapping({"/", "/admin/categories"})
    public String categoryPage() {
        return "admin/ajax-category";
    }

    @GetMapping("/admin/products")
    public String productPage() {
        return "admin/ajax-product";
    }
}