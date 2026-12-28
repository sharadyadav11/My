package com.example.personaldetails.controller;

import com.example.personaldetails.model.PersonalDetails;
import com.example.personaldetails.model.PersonalDetailsResponse;
import com.example.personaldetails.service.PersonalDetailsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/personal-details")
public class PersonalDetailsController {
    private final PersonalDetailsService service;

    public PersonalDetailsController(PersonalDetailsService service) {
        this.service = service;
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    @Operation(summary = "Submit personal details")
    @ApiResponse(responseCode = "201", description = "Personal details saved",
            content = @Content(schema = @Schema(implementation = PersonalDetailsResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @ApiResponse(responseCode = "500", description = "Unexpected persistence error")
    public ResponseEntity<PersonalDetailsResponse> submit(@Valid @RequestBody PersonalDetails details) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(details));
    }
}
