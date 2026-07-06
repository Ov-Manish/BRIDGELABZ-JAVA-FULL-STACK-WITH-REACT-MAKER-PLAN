package com.example.notification_service.client;

import com.example.notification_service.dto.NoteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "NOTES-SERVICE")
public interface NoteClient {

    // Calls the validation endpoint inside your Notes Service
    @GetMapping("/notes/validate/{id}")
    ResponseEntity<Boolean> validateNoteExists(
            @PathVariable("id") Long id,
            @RequestHeader("Authorization") String token
    );

    // Calls the get note by id endpoint inside your Notes Service
    @GetMapping("/notes/{id}")
    ResponseEntity<NoteDTO> getNoteById(
            @PathVariable("id") Long id,
            @RequestHeader("Authorization") String token
    );
}