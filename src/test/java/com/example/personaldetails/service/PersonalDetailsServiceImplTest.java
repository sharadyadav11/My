package com.example.personaldetails.service;

import com.example.personaldetails.entity.PersonalDetailsEntity;
import com.example.personaldetails.model.PersonalDetails;
import com.example.personaldetails.model.PersonalDetailsResponse;
import com.example.personaldetails.repository.PersonalDetailsRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonalDetailsServiceImplTest {
    @Mock
    private PersonalDetailsRepository repository;

    @InjectMocks
    private PersonalDetailsServiceImpl service;

    @Test
    void savesAndMapsPersonalDetails() {
        PersonalDetails details = details();
        PersonalDetailsEntity saved = entity(details);
        saved.setId(42L);
        when(repository.save(org.mockito.ArgumentMatchers.any(PersonalDetailsEntity.class))).thenReturn(saved);

        PersonalDetailsResponse response = service.save(details);

        ArgumentCaptor<PersonalDetailsEntity> captor = ArgumentCaptor.forClass(PersonalDetailsEntity.class);
        verify(repository).save(captor.capture());
        PersonalDetailsEntity mapped = captor.getValue();
        assertThat(mapped.getFirstName()).isEqualTo("Sharad");
        assertThat(mapped.getLastName()).isEqualTo("Yadav");
        assertThat(mapped.getDateOfBirth()).isEqualTo(LocalDate.of(1990, 5, 15));
        assertThat(mapped.getAddress()).isEqualTo("Gandhinagar, Gujarat");
        assertThat(mapped.getPinCode()).isEqualTo("382010");
        assertThat(response.id()).isEqualTo(42L);
        assertThat(response.message()).isEqualTo("Personal details saved successfully");
    }

    @Test
    void propagatesPersistenceFailure() {
        when(repository.save(org.mockito.ArgumentMatchers.any(PersonalDetailsEntity.class)))
                .thenThrow(new DataIntegrityViolationException("database failure"));

        assertThatThrownBy(() -> service.save(details()))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    private PersonalDetails details() {
        PersonalDetails details = new PersonalDetails();
        details.setFirstName("Sharad");
        details.setLastName("Yadav");
        details.setDateOfBirth(LocalDate.of(1990, 5, 15));
        details.setAddress("Gandhinagar, Gujarat");
        details.setPinCode("382010");
        return details;
    }

    private PersonalDetailsEntity entity(PersonalDetails details) {
        PersonalDetailsEntity entity = new PersonalDetailsEntity();
        entity.setFirstName(details.getFirstName());
        entity.setLastName(details.getLastName());
        entity.setDateOfBirth(details.getDateOfBirth());
        entity.setAddress(details.getAddress());
        entity.setPinCode(details.getPinCode());
        return entity;
    }
}
