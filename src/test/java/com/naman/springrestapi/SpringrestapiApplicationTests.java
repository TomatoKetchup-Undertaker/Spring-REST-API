package com.naman.springrestapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;

@SpringBootTest
@AutoConfigureMockMvc
class SpringRestApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloEndpointShouldWork() throws Exception {
        mockMvc.perform(get("/api/students/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Student REST API is working!"));
    }

    @Test
    void validStudentIdShouldWork() throws Exception {
        mockMvc.perform(get("/api/students")
                        .param("id", "1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Student ID: 1"));
    }

    @Test
    void invalidStudentIdShouldReturnBadRequest() throws Exception {
        mockMvc.perform(get("/api/students")
                        .param("id", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void corsShouldAllowCrossOriginRequests() throws Exception {
        mockMvc.perform(options("/api/students/hello")
                        .header("Origin", "http://localhost:3000")
                        .header("Access-Control-Request-Method", "GET"))
                .andExpect(status().isOk())
                .andExpect(header().exists(
                        "Access-Control-Allow-Origin"));
    }
}