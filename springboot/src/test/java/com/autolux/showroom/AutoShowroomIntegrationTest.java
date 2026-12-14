package com.autolux.showroom;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class AutoShowroomIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homeAndSearchAndDetailAndApiWork() throws Exception {
        mockMvc.perform(get("/home"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("STARLINE")))
                .andExpect(content().string(containsString("Mercedes-AMG GT 63 S")));

        mockMvc.perform(get("/search").param("keyword", "Mercedes").param("category", "all"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Mercedes-Benz")));

        mockMvc.perform(get("/car-detail").param("id", "1"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("car-1-2.jpg")))
                .andExpect(content().string(containsString("car-1-3.jpg")))
                .andExpect(content().string(containsString("car-1-4.jpg")));

        mockMvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(32))));
    }

    @Test
    void bookingAndContactValidateEmailAndSave() throws Exception {
        mockMvc.perform(post("/booking")
                        .param("ajax", "true")
                        .param("fullName", "Nguyen Van A")
                        .param("phone", "0905123456")
                        .param("email", ""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is("error")));

        mockMvc.perform(post("/booking")
                        .param("ajax", "true")
                        .param("fullName", "Nguyen Van A")
                        .param("phone", "0905123456")
                        .param("email", "khach@example.com")
                        .param("carId", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is("success")));

        mockMvc.perform(post("/contact")
                        .param("ajax", "true")
                        .param("fullName", "Tran Van B")
                        .param("phone", "0908123456")
                        .param("email", "contact@example.com")
                        .param("subject", "Tu van"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is("success")));
    }

    @Test
    void adminAuthAndCsrfProtectionWork() throws Exception {
        mockMvc.perform(get("/admin"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/home"));

        mockMvc.perform(post("/login")
                        .param("username", "admin")
                        .param("password", "wrongpass"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("không chính xác")));

        MvcResult loginResult = mockMvc.perform(post("/login")
                        .param("username", "admin")
                        .param("password", "admin123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin"))
                .andReturn();

        MockHttpSession session = (MockHttpSession) loginResult.getRequest().getSession(false);
        String csrf = (String) session.getAttribute("csrfToken");

        mockMvc.perform(get("/admin").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Quản Lý Kho Xe")));

        mockMvc.perform(post("/admin").session(session)
                        .param("action", "addCar")
                        .param("csrfToken", "invalid-token")
                        .param("name", "Blocked Car")
                        .param("brand", "Test")
                        .param("category", "sedan")
                        .param("price", "5000000000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin"));

        mockMvc.perform(post("/admin").session(session)
                        .param("action", "addCar")
                        .param("csrfToken", csrf)
                        .param("name", "Spring Boot Demo Coupe")
                        .param("brand", "Porsche")
                        .param("category", "sport")
                        .param("price", "9500000000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin#carsSection"));
    }
}
