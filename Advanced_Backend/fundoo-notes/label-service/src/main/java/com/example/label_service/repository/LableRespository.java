package com.example.label_service.repository;

import com.example.label_service.model.Label;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LableRespository extends JpaRepository<Label , Long> {
//    Fetch all labels belonging to a specific user
    List<Label> findByUserEmail(String email);

//    Find a specific label by ID and user email to ensure users can't touch each other's labels
    Optional<Label> findByIdAndUserEmail(Long id , String email);

//     Prevent duplicate labels with the exact same name for the same user
    boolean existsByNameAndUserEmail(String name , String email);

}
