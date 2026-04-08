package com.nimec.phsangerhausen.repository;



import com.nimec.phsangerhausen.model.Pizza;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class PizzaRepositoryTest {

    @Autowired
    private PizzaRepository repository;

    @Test
    void shouldFindOnlyActivePizzas() {
        // Arrange
        Pizza p1 = new Pizza("Active", "Desc", new BigDecimal("10"), "Cat", "url");
        p1.setActive(true);
        Pizza p2 = new Pizza("Inactive", "Desc", new BigDecimal("10"), "Cat", "url");
        p2.setActive(false);

        repository.saveAll(List.of(p1, p2));

        // Act
        List<Pizza> activePizzas = repository.findByActiveTrue();

        // Assert
        assertThat(activePizzas).hasSize(1);
        assertThat(activePizzas.get(0).getName()).isEqualTo("Active");
    }
}