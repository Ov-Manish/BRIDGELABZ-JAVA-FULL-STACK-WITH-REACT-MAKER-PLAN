package com.company.fundoo_notes.controller;

import com.company.fundoo_notes.constants.AppConstants;
import com.company.fundoo_notes.dto.ApiResponseDTO;
import com.company.fundoo_notes.dto.note.NoteRequestDTO;
import com.company.fundoo_notes.dto.note.NoteResponseDTO;
import com.company.fundoo_notes.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.NOTES_BASE)
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<NoteResponseDTO>> createNote(
            @Valid @RequestBody NoteRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(AppConstants.NOTE_CREATED,
                        noteService.createNote(requestDTO)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<NoteResponseDTO>> getNoteById(
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_FETCHED, noteService.getNoteById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<NoteResponseDTO>>> getAllNotes() {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_FETCHED, noteService.getAllNotes()));
    }

    @GetMapping("/pinned")
    public ResponseEntity<ApiResponseDTO<List<NoteResponseDTO>>> getPinnedNotes() {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_FETCHED, noteService.getPinnedNotes()));
    }

    @GetMapping("/archived")
    public ResponseEntity<ApiResponseDTO<List<NoteResponseDTO>>> getArchivedNotes() {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_FETCHED, noteService.getArchivedNotes()));
    }

    @GetMapping("/trash")
    public ResponseEntity<ApiResponseDTO<List<NoteResponseDTO>>> getTrashedNotes() {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_FETCHED, noteService.getTrashedNotes()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<NoteResponseDTO>> updateNote(
            @PathVariable Long id,
            @Valid @RequestBody NoteRequestDTO requestDTO) {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_UPDATED, noteService.updateNote(id, requestDTO)));
    }

    @PatchMapping("/{id}/pin")
    public ResponseEntity<ApiResponseDTO<NoteResponseDTO>> pinNote(
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_UPDATED, noteService.pinNote(id)));
    }

    @PatchMapping("/{id}/archive")
    public ResponseEntity<ApiResponseDTO<NoteResponseDTO>> archiveNote(
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_UPDATED, noteService.archiveNote(id)));
    }

    @PatchMapping("/{id}/trash")
    public ResponseEntity<ApiResponseDTO<NoteResponseDTO>> trashNote(
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_UPDATED, noteService.trashNote(id)));
    }

    @PatchMapping("/{id}/restore")
    public ResponseEntity<ApiResponseDTO<NoteResponseDTO>> restoreNote(
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_UPDATED, noteService.restoreNote(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> deleteNote(
            @PathVariable Long id) {
        noteService.deleteNotePermanently(id);
        return ResponseEntity.ok(ApiResponseDTO.success(AppConstants.NOTE_DELETED));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponseDTO<List<NoteResponseDTO>>> searchNotes(
            @RequestParam String keyword) {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_FETCHED, noteService.searchNotes(keyword)));
    }
}