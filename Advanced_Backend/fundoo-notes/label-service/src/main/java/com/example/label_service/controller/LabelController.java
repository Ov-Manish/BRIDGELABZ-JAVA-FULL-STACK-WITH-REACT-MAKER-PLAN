package com.example.label_service.controller;

import com.example.label_service.model.Label;
import com.example.label_service.service.LabelService;
import com.example.label_service.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/labels")
public class LabelController {

    @Autowired
    private LabelService labelService;

    @Autowired
    private JwtUtil jwtUtil;

    // 📋 Helper to extract token from standard Authorization Header
    private String getEmailFromToken(String authorizationHeader) {
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            String token = authorizationHeader.substring(7);
            return jwtUtil.extractEmail(token);
        }
        throw new RuntimeException("Missing or invalid Authorization header!");
    }

    // 🏷️ 1. Create a brand new label
    @PostMapping("/create")
    public ResponseEntity<Label> createLabel(
            @RequestParam String name,
            @RequestHeader("Authorization") String token) {
        String email = getEmailFromToken(token);
        return ResponseEntity.ok(labelService.createLabel(name, email));
    }

    // 🔍 2. Get all labels belonging to the logged-in user
    @GetMapping("/my-labels")
    public ResponseEntity<List<Label>> getMyLabels(@RequestHeader("Authorization") String token) {
        String email = getEmailFromToken(token);
        return ResponseEntity.ok(labelService.getLabelsByUser(email));
    }

    // 🔗 3. Link a Note to a Label (Now automatically triggers the Feign Client via the service layer)
    @PostMapping("/map")
    public ResponseEntity<String> mapLabelToNote(
            @RequestParam Long noteId,
            @RequestParam Long labelId,
            @RequestHeader("Authorization") String token) {
        String email = getEmailFromToken(token);
        return ResponseEntity.ok(labelService.addLabelToNote(noteId, labelId, email));
    }

    // ❌ 4. Unlink a Label from a Note
    @DeleteMapping("/unmap")
    public ResponseEntity<String> unmapLabelFromNote(
            @RequestParam Long noteId,
            @RequestParam Long labelId,
            @RequestHeader("Authorization") String token) {
        String email = getEmailFromToken(token);
        return ResponseEntity.ok(labelService.removeLabelFromNote(noteId, labelId, email));
    }

    // 📂 5. Get all labels currently attached to a single note
    @GetMapping("/note/{noteId}")
    public ResponseEntity<List<Label>> getLabelsByNote(@PathVariable Long noteId) {
        return ResponseEntity.ok(labelService.getLabelsByNoteId(noteId));
    }
}