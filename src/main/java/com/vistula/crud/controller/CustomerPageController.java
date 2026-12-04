package com.vistula.crud.controller;

import com.vistula.crud.model.Customer;
import com.vistula.crud.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

// Simple web page (GUI) for the same customers that the REST API uses.
// Open http://localhost:8080 in the browser.
@Controller
public class CustomerPageController {

    private final CustomerService customerService;

    public CustomerPageController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/")
    public String showList(Model model) {
        model.addAttribute("customers", customerService.getAll());
        model.addAttribute("customer", new Customer()); // empty object for the "add" form
        return "customers";
    }

    @PostMapping("/customers/add")
    public String addCustomer(@Valid @ModelAttribute("customer") Customer customer, BindingResult result, Model model) {
        if (result.hasErrors()) {
            // show the page again with error messages
            model.addAttribute("customers", customerService.getAll());
            return "customers";
        }
        customerService.create(customer);
        return "redirect:/";
    }

    @GetMapping("/customers/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Customer customer = customerService.getById(id).orElse(null);
        if (customer == null) {
            return "redirect:/";
        }
        model.addAttribute("customer", customer);
        return "edit-customer";
    }

    @PostMapping("/customers/edit/{id}")
    public String updateCustomer(@PathVariable Long id, @Valid @ModelAttribute("customer") Customer customer,
                                 BindingResult result) {
        if (result.hasErrors()) {
            customer.setId(id);
            return "edit-customer";
        }
        customerService.update(id, customer);
        return "redirect:/";
    }

    @PostMapping("/customers/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.delete(id);
        return "redirect:/";
    }
}
