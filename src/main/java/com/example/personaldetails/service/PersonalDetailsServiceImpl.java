package com.example.personaldetails.service;

import com.example.personaldetails.entity.PersonalDetailsEntity;
import com.example.personaldetails.model.PersonalDetails;
import com.example.personaldetails.model.PersonalDetailsResponse;
import com.example.personaldetails.repository.PersonalDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class PersonalDetailsServiceImpl implements PersonalDetailsService {
    private final PersonalDetailsRepository repository;

    public PersonalDetailsServiceImpl(PersonalDetailsRepository repository) {
        this.repository = repository;
    }

    @Override
    public PersonalDetailsResponse save(PersonalDetails details) {
        PersonalDetailsEntity entity = new PersonalDetailsEntity();
        entity.setFirstName(details.getFirstName());
        entity.setLastName(details.getLastName());
        entity.setDateOfBirth(details.getDateOfBirth());
        entity.setAddress(details.getAddress());
        entity.setPinCode(details.getPinCode());

        PersonalDetailsEntity saved = repository.save(entity);
        return new PersonalDetailsResponse(
                saved.getId(),
                saved.getFirstName(),
                saved.getLastName(),
                saved.getDateOfBirth(),
                saved.getAddress(),
                saved.getPinCode(),
                "Personal details saved successfully"
        );
    }
}
