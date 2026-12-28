package com.example.personaldetails.repository;

import com.example.personaldetails.entity.PersonalDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonalDetailsRepository extends JpaRepository<PersonalDetailsEntity, Long> {
}
