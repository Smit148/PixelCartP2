package com.example.PixelCartP2.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.PixelCartP2.model.Product;
import com.example.PixelCartP2.model.enums.Category;
import com.example.PixelCartP2.service.ProductService;

@Controller
@RequestMapping("/admin/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String viewPets(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "admin/product/view_product";
    }

    @GetMapping("/add")
    public String addPetForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", Category.values());
        return "admin/product/add_product";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product,
            @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        if (!imageFile.isEmpty()) {
            product.setImage(imageFile.getBytes());
        }

        productService.saveProduct(product);
        return "redirect:/admin/products";
    }

    @GetMapping("/update/{id}")
    public String updatePetForm(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id).orElse(new Product());
        model.addAttribute("product", product);
        model.addAttribute("categories", Category.values());
        return "admin/product/update_pet";
    }

    @PostMapping("/update")
    public String updatePet(@ModelAttribute Product product,
            @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        if (!imageFile.isEmpty()) {
            product.setImage(imageFile.getBytes());
        }

        productService.saveProduct(product);
        return "redirect:/admin/pets";
    }

    @GetMapping("/delete/{id}")
    public String deletePet(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/admin/pets";
    }

    @GetMapping("/images/{id}")
    @ResponseBody // returned raw object directly to the HTTP response body not the template.
    public byte[] getImage(@PathVariable Long id) {
        return productService.getProductImage(id);
    }
}