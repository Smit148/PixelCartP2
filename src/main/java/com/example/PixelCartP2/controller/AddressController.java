package com.example.PixelCartP2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.PixelCartP2.model.Address;
import com.example.PixelCartP2.service.AddressService;
import com.example.PixelCartP2.service.UserService;

@Controller
@RequestMapping("/admin/addresses")
public class AddressController {

    private final AddressService addressService;
    private final UserService userService;

    public AddressController(AddressService addressService, UserService userService) {
        this.addressService = addressService;
        this.userService = userService;
    }

    @GetMapping
    public String viewAddresses(Model model) {
        model.addAttribute("addresses", addressService.getAllAddresses());
        return "admin/address/view_address";
    }

    @GetMapping("/add")
    public String addAddressForm(Model model) {
        model.addAttribute("address", new Address());
        model.addAttribute("users", userService.getAllUsers());
        return "admin/address/add_address";
    }

    @PostMapping("/add")
    public String addAddress(@ModelAttribute Address address) {
        addressService.saveAddress(address);
        return "redirect:/admin/addresses";
    }

    @GetMapping("/update/{id}")
    public String updateAddressForm(@PathVariable Long id, Model model) {
        Address address = addressService.getAddressById(id).orElse(new Address());

        model.addAttribute("address", address);
        model.addAttribute("users", userService.getAllUsers());
        return "admin/address/update_address";
    }

    @PostMapping("/update")
    public String updateAddress(@ModelAttribute Address address) {
        addressService.saveAddress(address);
        return "redirect:/admin/addresses";
    }

    @GetMapping("/delete/{id}")
    public String deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return "redirect:/admin/addresses";
    }

}
