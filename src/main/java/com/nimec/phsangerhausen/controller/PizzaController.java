package com.nimec.phsangerhausen.controller;


import com.nimec.phsangerhausen.model.Pizza;
import com.nimec.phsangerhausen.repository.PizzaRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pizzas")
public class PizzaController {

    private final PizzaRepository pizzaRepository;

    /* * Constructor injection for the repository.
     * Spring will automatically provide the implementation of PizzaRepository.
     */
    public PizzaController(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    /* * Handles GET requests to /api/pizzas.
     * Returns a list of all pizzas stored in the H2 database.
     */
    @GetMapping
    public List<Pizza> getAllPizzas() {
        return pizzaRepository.findAll();
    }
}