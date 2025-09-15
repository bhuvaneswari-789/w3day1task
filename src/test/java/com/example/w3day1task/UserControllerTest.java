package com.example.w3day1task;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.*;

import java.nio.file.*;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final Path logPath = Paths.get("logs/w3day1testoutputs.log");

    private void logResult(String label, MvcResult result) throws Exception {
        String logEntry = "\n=== " + label + " ===\n" + result.getResponse().getContentAsString() + "\n";
        Files.write(logPath, logEntry.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    @Test
    @Order(1)
    public void testCreateValidUser() throws Exception {
        String userJson = objectMapper.writeValueAsString(new TestUser("Bhuvan", "bhuvan@example.com", "9876543210",
                "1990-01-01", "123456789012", "ABCDE1234F"));

        MvcResult result = mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
                .andExpect(status().isCreated())
                .andReturn();

        logResult("Create Valid User", result);
    }

    @Test
    @Order(2)
    public void testCreateInvalidUser() throws Exception {
        String userJson = objectMapper.writeValueAsString(new TestUser("", "invalid-email", "12345",
                "2025-01-01", "abc", "123"));

        MvcResult result = mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
                .andExpect(status().isBadRequest())
                .andReturn();

        logResult("Create Invalid User", result);
    }

    @Test
    @Order(3)
    public void testGetAllUsers() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andReturn();

        logResult("Get All Users", result);
    }

    @Test
    @Order(4)
    public void testSearchByEmail() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/users/search")
                .param("field", "email")
                .param("value", "bhuvan@example.com"))
                .andExpect(status().isOk())
                .andReturn();

        logResult("Search by Email", result);
    }

    @Test
    @Order(5)
    public void testSearchByUsername() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/users/search")
                .param("field", "username")
                .param("value", "Bhuvan"))
                .andExpect(status().isOk())
                .andReturn();

        logResult("Search by Username", result);
    }

    @Test
    @Order(6)
    public void testSearchByPhoneNumber() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/users/search")
                .param("field", "phoneNumber")
                .param("value", "9876543210"))
                .andExpect(status().isOk())
                .andReturn();

        logResult("Search by Phone Number", result);
    }

    @Test
    @Order(7)
    public void testSearchByPanNumber() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/users/search")
                .param("field", "panNumber")
                .param("value", "ABCDE1234F"))
                .andExpect(status().isOk())
                .andReturn();

        logResult("Search by PAN Number", result);
    }

    @Test
    @Order(8)
    public void testSearchByAadharNumber() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/users/search")
                .param("field", "aadharNumber")
                .param("value", "123456789012"))
                .andExpect(status().isOk())
                .andReturn();

        logResult("Search by Aadhar Number", result);
    }

    @Test
    @Order(9)
    public void testSearchByDob() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/users/search")
                .param("field", "dob")
                .param("value", "1990-01-01"))
                .andExpect(status().isOk())
                .andReturn();

        logResult("Search by DOB", result);
    }

    @Test
    @Order(10)
    public void testSearchByUserId() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/users/search")
                .param("field", "userId")
                .param("value", "1"))
                .andExpect(status().isOk())
                .andReturn();

        logResult("Search by User ID", result);
    }

    // Helper class for test data
    static class TestUser {
        public String username;
        public String email;
        public String phoneNumber;
        public String dob;
        public String aadharNumber;
        public String panNumber;

        public TestUser(String username, String email, String phoneNumber, String dob, String aadharNumber, String panNumber) {
            this.username = username;
            this.email = email;
            this.phoneNumber = phoneNumber;
            this.dob = dob;
            this.aadharNumber = aadharNumber;
            this.panNumber = panNumber;
        }
    }
}
