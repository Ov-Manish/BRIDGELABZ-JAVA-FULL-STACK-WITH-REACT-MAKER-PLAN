package com.example.search_service.controller;

import com.example.search_service.dto.NoteDTO;
import com.example.search_service.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping
    public ResponseEntity<List<NoteDTO>> searchNotes(
            @RequestParam(required = false) String keyword,
            @RequestHeader("Authorization") String token) {

        List<NoteDTO> results = searchService.searchNotesByKeyword(keyword, token);
        return ResponseEntity.ok(results);
    }
}