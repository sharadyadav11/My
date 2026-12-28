package com.example.personaldetails.model;

import java.time.LocalDate;

public record PersonalDetailsResponse(
        Long id,
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        String address,
        String pinCode,
        String message
) {
}
