package com.nimec.phsangerhausen;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void publicPagesShouldBeAccessible() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().isOk());
        mockMvc.perform(get("/menu")).andExpect(status().isOk());
    }

    @Test
    void adminPageShouldRedirectToLogin() throws Exception {
        // Проверяем, что неавторизованного юзера редиректит на логин (302)
        mockMvc.perform(get("/admin")).andExpect(status().is3xxRedirection());
    }

    @Test
    @WithMockUser(roles = "ADMIN") // Симулируем вход админа
    void adminPageShouldBeAccessibleForAdmin() throws Exception {
        mockMvc.perform(get("/admin")).andExpect(status().isOk());
    }
}