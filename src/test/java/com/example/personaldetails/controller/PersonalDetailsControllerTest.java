package com.example.personaldetails.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.example.personaldetails.model.PersonalDetailsResponse;
import com.example.personaldetails.service.PersonalDetailsService;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

@WebMvcTest(PersonalDetailsController.class)
class PersonalDetailsControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PersonalDetailsService service;

    @Test
    void submitValidPersonalDetailsReturnsCreated() throws Exception {
        when(service.save(any())).thenReturn(new PersonalDetailsResponse(
                1L, "Sharad", "Yadav", LocalDate.of(1990, 5, 15),
                "Gandhinagar, Gujarat", "382010",
                "Personal details saved successfully"));
        mockMvc.perform(post("/api/v1/personal-details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": "Sharad",
                                  "lastName": "Yadav",
                                  "dateOfBirth": "1990-05-15",
                                  "address": "Gandhinagar, Gujarat",
                                  "pinCode": "382010"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.firstName").value("Sharad"))
                .andExpect(jsonPath("$.lastName").value("Yadav"))
                .andExpect(jsonPath("$.dateOfBirth").value("1990-05-15"))
                .andExpect(jsonPath("$.address").value("Gandhinagar, Gujarat"))
                .andExpect(jsonPath("$.pinCode").value("382010"))
                .andExpect(jsonPath("$.message").value("Personal details saved successfully"));
    }

    @Test
    void missingAndBlankFieldsReturnFieldErrors() throws Exception {
        mockMvc.perform(post("/api/v1/personal-details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": " ",
                                  "lastName": "",
                                  "dateOfBirth": "1990-05-15",
                                  "address": "",
                                  "pinCode": "382010"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.firstName").value("First name is required"))
                .andExpect(jsonPath("$.errors.lastName").value("Last name is required"))
                .andExpect(jsonPath("$.errors.address").value("Address is required"));
    }

    @Test
    void malformedJsonReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/personal-details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Validation failed"));
    }

    @Test
    void unsupportedContentTypeReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/personal-details")
                        .contentType(MediaType.TEXT_PLAIN)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void invalidPinCodesReturnPinError() throws Exception {
        for (String pinCode : new String[]{"38201", "3820101", "38201a", "382 10"}) {
            mockMvc.perform(post("/api/v1/personal-details")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("""
                                    {
                                      "firstName": "Sharad",
                                      "lastName": "Yadav",
                                      "dateOfBirth": "1990-05-15",
                                      "address": "Gandhinagar",
                                      "pinCode": "%s"
                                    }
                                    """.formatted(pinCode)))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.errors.pinCode").value("PIN code must contain exactly 6 digits"));
        }
    }

    @Test
    void futureAndMissingDateReturnDateErrors() throws Exception {
        mockMvc.perform(post("/api/v1/personal-details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": "Sharad",
                                  "lastName": "Yadav",
                                  "dateOfBirth": "2099-05-15",
                                  "address": "Gandhinagar",
                                  "pinCode": "382010"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.dateOfBirth").exists());
    }

    @Test
    void invalidCalendarDateReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/personal-details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": "Sharad",
                                  "lastName": "Yadav",
                                  "dateOfBirth": "2026-02-29",
                                  "address": "Gandhinagar",
                                  "pinCode": "382010"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Validation failed"));
    }

    @Test
    void emptyRequestBodyReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/personal-details")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void persistenceFailureReturnsSafeInternalServerError() throws Exception {
        when(service.save(any())).thenThrow(new RuntimeException("database details"));
        mockMvc.perform(post("/api/v1/personal-details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": "Sharad",
                                  "lastName": "Yadav",
                                  "dateOfBirth": "1990-05-15",
                                  "address": "Gandhinagar",
                                  "pinCode": "382010"
                                }
                                """))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.message").value("An unexpected server error occurred"));
    }
}
