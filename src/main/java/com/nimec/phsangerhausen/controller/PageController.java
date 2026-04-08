package com.nimec.phsangerhausen.controller;

import com.nimec.phsangerhausen.model.Pizza;
import com.nimec.phsangerhausen.repository.PizzaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PageController {


    private final PizzaRepository pizzaRepository;
    // Spring injects the repository here
    public PageController(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("activePage", "home");
        return "index";
    }

    @GetMapping("/menu")
    public String menu(Model model) {
        model.addAttribute("activePage", "menu");
        model.addAttribute("pizzas", pizzaRepository.findAll());
        return "menu";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("activePage", "about");
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("activePage", "contact");
        return "contact";
    }

    /* * * Display the Admin Dashboard
     */
    @GetMapping("/admin")
    public String adminPanel(Model model) {
        model.addAttribute("activePage", "admin");
        model.addAttribute("pizzas", pizzaRepository.findAll());
        model.addAttribute("newPizza", new Pizza()); // Empty object for the form
        return "admin";
    }

    @PostMapping("/admin/add")
    public String addPizza(@ModelAttribute Pizza pizza) {
        pizzaRepository.save(pizza);
        return "redirect:/admin"; // Refresh the page to see changes
    }

    @GetMapping("/admin/delete/{id}")
    public String deletePizza(@PathVariable Long id) {
        pizzaRepository.deleteById(id);
        return "redirect:/admin";
    }
    @PostMapping("/admin/update/{id}")
    public String updatePizza(@PathVariable Long id, @ModelAttribute Pizza pizza) {
        pizza.setId(id); // Ensure we are updating the existing record
        pizzaRepository.save(pizza);
        return "redirect:/admin";
    }
    // Display the edit form for a specific pizza
    @GetMapping("/admin/edit/{id}")
    public String editPizzaForm(@PathVariable Long id, Model model) {
        Pizza pizza = pizzaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid pizza Id:" + id));
        model.addAttribute("pizza", pizza);
        model.addAttribute("activePage", "admin");
        return "admin-edit";
    }



}