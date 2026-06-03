package com.company.fundoo_notes.service;


import com.company.fundoo_notes.dto.note.NoteRequestDTO;
import com.company.fundoo_notes.dto.note.NoteResponseDTO;

import java.util.List;

public interface NoteService {
    NoteResponseDTO createNote(NoteRequestDTO requestDTO);
    NoteResponseDTO getNoteById(Long id);
    List<NoteResponseDTO> getAllNotes();
    List<NoteResponseDTO> getPinnedNotes();
    List<NoteResponseDTO> getArchivedNotes();
    List<NoteResponseDTO> getTrashedNotes();
    NoteResponseDTO updateNote(Long id, NoteRequestDTO requestDTO);
    NoteResponseDTO pinNote(Long id);
    NoteResponseDTO archiveNote(Long id);
    NoteResponseDTO trashNote(Long id);
    NoteResponseDTO restoreNote(Long id);
    void deleteNotePermanently(Long id);
    List<NoteResponseDTO> searchNotes(String keyword);
}