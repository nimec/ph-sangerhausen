package com.nimec.phsangerhausen.config;

import com.nimec.phsangerhausen.model.Pizza;
import com.nimec.phsangerhausen.repository.PizzaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DatabaseLoader implements CommandLineRunner {

    private final PizzaRepository pizzaRepository;

    public DatabaseLoader(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (pizzaRepository.count() == 0) {
            System.out.println("Datenbank ist leer. Initialisierung...");

            pizzaRepository.save(new Pizza(
                    "Margherita",
                    "Klassische Pizza mit Tomatensauce, frischem Mozzarella und Basilikum",
                    new BigDecimal("8.50"),
                    "Klassiker",
                    "https://images.unsplash.com/photo-1574071318508-1cdbad80ad38?q=80&w=500"
            ));

            pizzaRepository.save(new Pizza(
                    "Salami",
                    "Würzige italienische Salami, Mozzarella und hausgemachte Tomatensauce",
                    new BigDecimal("10.90"),
                    "Klassiker",
                    "https://images.unsplash.com/photo-1628840042765-356cda07504e?q=80&w=500"
            ));

            pizzaRepository.save(new Pizza(
                    "Tonno",
                    "Thunfisch, rote Zwiebeln, Oliven und zarter Mozzarella",
                    new BigDecimal("11.50"),
                    "Meeresfrüchte",
                    "https://images.unsplash.com/photo-1573821663912-569905455b1c?q=80&w=500"
            ));

            pizzaRepository.save(new Pizza(
                    "Vegetaria",
                    "Frisches Gemüse: Paprika, Champignons, Mais und Tomaten",
                    new BigDecimal("9.50"),
                    "Vegetarisch",
                    "https://images.unsplash.com/photo-1513104890138-7c749659a591?q=80&w=500"
            ));

            System.out.println("Initialdaten wurden erfolgreich geladen.");
        }
    }
}