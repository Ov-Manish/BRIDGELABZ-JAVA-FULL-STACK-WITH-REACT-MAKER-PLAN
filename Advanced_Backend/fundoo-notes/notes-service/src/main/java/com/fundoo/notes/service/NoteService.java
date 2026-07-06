package com.fundoo.notes.service;

import com.fundoo.notes.exception.ResourceNotFoundException;
import com.fundoo.notes.exception.UnauthorizedAccessException;
import com.fundoo.notes.model.Note;
import com.fundoo.notes.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.security.PublicKey;
import java.util.List;

@Service
public class NoteService {
    @Autowired
    private NoteRepository noteRepository;

//    Save a brand-new Note linked to the user's Email

    public Note createNote(Note note , String userEmail){
        note.setUserEmail(userEmail);
        return noteRepository.save(note);
    }


//    Retrive All Active User Notes (Excluding soft-deleted notes)
    public List<Note> getAllNotesByUser(String userEmail){
        return noteRepository.findByUserEmailAndIsDeletedFalse(userEmail);
    }

//    GET NOTE BY ID
    public Note getNoteById(Long noteId  , String email){
        Note existingNote = noteRepository.findById(noteId)
                .orElseThrow(()-> new ResourceNotFoundException("Note not Found With ID : "+noteId));

        if (existingNote.isDeleted()) {
            throw new ResourceNotFoundException("Note not Found With ID : "+noteId);
        }

        if (!existingNote.getUserEmail().equals(email)){
            throw new UnauthorizedAccessException("Unauthorized Email : You do not own this note!");
        }

        return existingNote;
    }

//    Update Note service
public Note updateNote(Long noteId, Note updatedNoteDetails, String email) {
    // 1. Find the existing note or throw an exception if it doesn't exist
    Note existingNote = noteRepository.findById(noteId)
            .orElseThrow(() -> new ResourceNotFoundException("Note not found with id: " + noteId));

    if (existingNote.isDeleted()) {
        throw new ResourceNotFoundException("Note not found with id: " + noteId);
    }

    // 2. Security Check: Ensure the verified token email matches the note's owner email
    if (!existingNote.getUserEmail().equals(email)) {
        throw new UnauthorizedAccessException("Unauthorized Email: You do not own this note!");
    }

    // 3. Update the fields
    existingNote.setTitle(updatedNoteDetails.getTitle());
    existingNote.setDescription(updatedNoteDetails.getDescription());

    // 4. Save back to the database
    return noteRepository.save(existingNote);
}


//    Deleting Note (Soft Delete)
    public void deleteNote( Long noteId  , String email){
        Note founNote = noteRepository.findById(noteId)
                .orElseThrow(()-> new ResourceNotFoundException("Note not found with ID: " + noteId));

        if (founNote.isDeleted()) {
            throw new ResourceNotFoundException("Note not found with ID: " + noteId);
        }

        if (!founNote.getUserEmail().equals(email)){
            throw new UnauthorizedAccessException("Unauthorized Email: You do not own this note!");
        }

        founNote.setDeleted(true);
        noteRepository.save(founNote);
    }

//    Undo Deleting Note (Restore Note)
    public Note undoDeleteNote(Long noteId, String email) {
        Note founNote = noteRepository.findById(noteId)
                .orElseThrow(() -> new ResourceNotFoundException("Note not found with ID: " + noteId));

        if (!founNote.getUserEmail().equals(email)) {
            throw new UnauthorizedAccessException("Unauthorized Email: You do not own this note!");
        }

        if (!founNote.isDeleted()) {
            throw new RuntimeException("Note is not deleted and does not need to be restored!");
        }

        founNote.setDeleted(false);
        return noteRepository.save(founNote);
    }


    public boolean checkIfNoteExists(Long id) {
        return noteRepository.existsById(id);
    }




}
