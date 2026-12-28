package com.example.personaldetails;

import com.example.personaldetails.entity.PersonalDetailsEntity;
import com.example.personaldetails.repository.PersonalDetailsRepository;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PersonalDetailsIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PersonalDetailsRepository repository;

    @Test
    void validSubmissionIsSavedAndReturned() throws Exception {
        MvcResult result = mockMvc.perform(post("/api/v1/personal-details")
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
                .andExpect(jsonPath("$.message").value("Personal details saved successfully"))
                .andReturn();

        Number id = JsonPath.read(result.getResponse().getContentAsString(), "$.id");
        PersonalDetailsEntity saved = repository.findById(id.longValue()).orElseThrow();
        assertThat(saved.getId()).isEqualTo(id.longValue());
        assertThat(saved.getFirstName()).isEqualTo("Sharad");
        assertThat(saved.getLastName()).isEqualTo("Yadav");
        assertThat(saved.getDateOfBirth()).isEqualTo(LocalDate.of(1990, 5, 15));
        assertThat(saved.getAddress()).isEqualTo("Gandhinagar, Gujarat");
        assertThat(saved.getPinCode()).isEqualTo("382010");
    }
}
