package com.example.personaldetails.repository;

import com.example.personaldetails.entity.PersonalDetailsEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class PersonalDetailsRepositoryTest {
    @Autowired
    private PersonalDetailsRepository repository;

    @Test
    void savesAndRetrievesAllPersonalDetails() {
        PersonalDetailsEntity entity = new PersonalDetailsEntity();
        entity.setFirstName("Sharad");
        entity.setLastName("Yadav");
        entity.setDateOfBirth(LocalDate.of(1990, 5, 15));
        entity.setAddress("Gandhinagar, Gujarat");
        entity.setPinCode("382010");

        PersonalDetailsEntity saved = repository.saveAndFlush(entity);
        PersonalDetailsEntity found = repository.findById(saved.getId()).orElseThrow();

        assertThat(saved.getId()).isPositive();
        assertThat(found.getFirstName()).isEqualTo("Sharad");
        assertThat(found.getLastName()).isEqualTo("Yadav");
        assertThat(found.getDateOfBirth()).isEqualTo(LocalDate.of(1990, 5, 15));
        assertThat(found.getAddress()).isEqualTo("Gandhinagar, Gujarat");
        assertThat(found.getPinCode()).isEqualTo("382010");
    }
}
