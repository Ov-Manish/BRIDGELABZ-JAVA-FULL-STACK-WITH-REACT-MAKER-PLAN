package com.example.search_service.client;

import com.example.search_service.dto.NoteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(name = "NOTES-SERVICE") // Fetches dynamically from Eureka
public interface NoteClient {

    // your note-service has a route that returns a user's notes using their JWT token
    @GetMapping("/notes/all")
    ResponseEntity<List<NoteDTO>> getUserNotes(@RequestHeader("Authorization") String token);
}