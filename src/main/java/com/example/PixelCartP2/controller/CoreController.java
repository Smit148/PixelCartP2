package com.example.PixelCartP2.controller;

import com.example.PixelCartP2.model.Product;
import com.example.PixelCartP2.model.enums.Category;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.PixelCartP2.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CoreController {

    private final ProductService productService;

    public CoreController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/PC")
    public String PC(Model model) {
        model.addAttribute("Products", productService.getProductsByCategory(Category.PC));
        return "PC";
    }

    @GetMapping("/console")
    public String console(Model model) {
        model.addAttribute("Products", productService.getProductsByCategory(Category.Console));
        return "console";
    }

    @GetMapping("/gear")
    public String gear(Model model) {
        model.addAttribute("Products", productService.getProductsByCategory(Category.Accessories));
        return "gear";
    }

    // ====================================================== Image
    // ======================================================

    @GetMapping("/images/{id}")
    @ResponseBody // returned raw object directly to the HTTP response body not the template.
    public byte[] getImage(@PathVariable long id) {
        return productService.getProductImage(id);
    }

    @GetMapping("/Product-details/{id}")
    public String ProductDetails(@PathVariable long id, Model model) {
        Product Product = productService.getProductById(id).orElseThrow();
        model.addAttribute("Products", Product);
        return "Product_details"; // templates/Product_details.html
    }

}
