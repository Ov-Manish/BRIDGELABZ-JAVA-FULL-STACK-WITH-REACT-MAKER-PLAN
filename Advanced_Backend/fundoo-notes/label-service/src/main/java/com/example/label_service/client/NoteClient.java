package com.example.label_service.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "NOTES-SERVICE" , path = "/notes")
public interface NoteClient  {

    @GetMapping("/validate/{id}")
    ResponseEntity<Boolean> checkNoteExists(@PathVariable("id") Long id );
}
