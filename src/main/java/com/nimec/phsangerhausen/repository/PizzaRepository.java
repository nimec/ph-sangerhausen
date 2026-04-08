package com.nimec.phsangerhausen.repository;

import com.nimec.phsangerhausen.model.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, Long> {

    /* * Fetch only active pizzas to display on the website
     */
    List<Pizza> findByActiveTrue();
}