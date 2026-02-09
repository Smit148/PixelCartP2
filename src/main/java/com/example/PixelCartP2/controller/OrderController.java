package com.example.PixelCartP2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.PixelCartP2.model.Order;
import com.example.PixelCartP2.service.AddressService;
import com.example.PixelCartP2.service.OrderService;
import com.example.PixelCartP2.service.ProductService;
import com.example.PixelCartP2.service.UserService;

@Controller
@RequestMapping("/admin/orders")
public class OrderController {

    private final OrderService orderService;
    private final ProductService productService;
    private final AddressService addressService;
    private final UserService userService;

    public OrderController(OrderService orderService, ProductService productService, AddressService addressService,
            UserService userService) {
        this.orderService = orderService;
        this.productService = productService;
        this.addressService = addressService;
        this.userService = userService;
    }

    @GetMapping
    public String viewOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "admin/order/view_order";
    }

    @GetMapping("/add")
    public String addOrderForm(Model model) {
        model.addAttribute("order", new Order());
        model.addAttribute("pets", productService.getAllProducts());
        model.addAttribute("addresses", addressService.getAllAddresses());
        model.addAttribute("users", userService.getAllUsers());
        return "admin/order/add_order";
    }

    @PostMapping("/add")
    public String addOrder(@ModelAttribute Order order) {
        orderService.placeOrder(order);
        return "redirect:/admin/orders";
    }

    @GetMapping("/update/{id}")
    public String updateOrderForm(@PathVariable Long id, Model model) {
        Order order = orderService.getOrderById(id).orElse(new Order());

        model.addAttribute("order", order);
        model.addAttribute("pets", productService.getAllProducts());
        model.addAttribute("addresses", addressService.getAllAddresses());
        return "admin/order/update_order";
    }

    @PostMapping("/update")
    public String updateOrder(@ModelAttribute Order order) {
        orderService.updateOrder(order);
        return "redirect:/admin/orders";
    }

    @GetMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return "redirect:/admin/orders";
    }
}