package com.example.personaldetails.service;

import com.example.personaldetails.model.PersonalDetails;
import com.example.personaldetails.model.PersonalDetailsResponse;

public interface PersonalDetailsService {
    PersonalDetailsResponse save(PersonalDetails details);
}
