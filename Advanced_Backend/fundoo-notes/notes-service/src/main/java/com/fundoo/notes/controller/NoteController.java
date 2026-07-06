package com.fundoo.notes.controller;


import com.fundoo.notes.model.Note;
import com.fundoo.notes.service.NoteService;
import com.fundoo.notes.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @Autowired
    private JwtUtil jwtUtil;

//     --------------------------------- Check your repository to see if the note is present : ---------------------------------------

    @GetMapping("/validate/{id}")
    public ResponseEntity<Boolean> checkNoteExist(
            @PathVariable("id") Long id
    ){
        boolean exists  = noteService.checkIfNoteExists(id);
        return ResponseEntity.ok(exists);
    }


//    ---------------------------------CREATING NOTE : ---------------------------------------

    @PostMapping("/create")
    public ResponseEntity<?> createNote(@RequestBody Note note , @RequestHeader("Authorization") String tokenHeader){

//        System.out.println("----///---> "+tokenHeader);
//        This Condition will check if the Authorization Header Token is missing or Incorrect
        if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or Invalid Authorization header Token");
        }

//        Extract the actual JWT String out of "Bearer <token> "

        String token = tokenHeader.substring(7);
        System.out.println(" ---> "+token);

//        Valdating the Token expiration
        if (!jwtUtil.validateToken(token)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token is Expired or INVALID !!!");
        }

//        Extract the User Email from token and save the Note

        String email = jwtUtil.extractEmail(token);
        Note savedNote = noteService.createNote(note,email);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedNote);
    }

//     ---------------------------------GET ALL NOTES : -------------------------------------
    @GetMapping("/all")
    public ResponseEntity<?> getAllNote(@RequestHeader("Authorization") String tokenHeader ){
        if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or Invlaid Authorization header Token");
        }

        String token = tokenHeader.substring(7);
        if (!jwtUtil.validateToken(token)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token has Expired and Invalid");
        }

        String email = jwtUtil.extractEmail(token);
        List<Note> notes = noteService.getAllNotesByUser(email);

        return ResponseEntity.ok(notes);

    }

//     --------------------------------- GET NOTES BY ID  : -------------------------------------
        @GetMapping("/{id}")
        public ResponseEntity<?> getNoteById(
                @PathVariable("id") Long id,
                @RequestHeader("Authorization") String tokenHeader
        ){
            if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")){
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Invalid Token or Missing Token");
            }

            String token  = tokenHeader.substring(7);
            if (!jwtUtil.validateToken(token)){
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Unauthorized Token : Invalid Token");
            }

            try {
            String email = jwtUtil.extractEmail(token);
            Note note = noteService.getNoteById(id , email);

            return ResponseEntity.ok(note);

            }catch (RuntimeException e){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(e.getMessage());
            }


        }
//     --------------------------------- UPDATE ALL NOTES : -------------------------------------
        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateNote(
            @PathVariable("id") Long noteId,
            @RequestBody Note updatedNoteDetails,
            @RequestHeader("Authorization") String tokenHeader) {

    // Same robust validation check we fixed in getAllNotes
            if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Missing or Invalid Authorization header Token");
        }

    String token = tokenHeader.substring(7);
    if (!jwtUtil.validateToken(token)) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Token has Expired or is Invalid");
    }

    try {
        String email = jwtUtil.extractEmail(token);
        Note note = noteService.updateNote(noteId, updatedNoteDetails, email);
        return ResponseEntity.ok(note);
    } catch (RuntimeException e) {
        // Catching unauthorized or not found errors gracefully
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
}





//    --------------------------------- DELETING NOTES : -------------------------------------

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNote(
            @PathVariable("id") Long noteId,
            @RequestHeader("Authorization") String tokenHeader
    ){
        if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Unauthorized Token : Invalid Token or Missing Token");
        }

//        Checking the Expiration Date
        String token = tokenHeader.substring(7);
        if (!jwtUtil.validateToken(token)){
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token has Expired or is Invalid");
        }

//        Extracting the Email and deleting (exceptions handled by GlobalExceptionHandler)
        String email  = jwtUtil.extractEmail(token);
        noteService.deleteNote(noteId , email);
        return ResponseEntity.ok("Note Deleted Successfully");
    }

//    --------------------------------- UNDO DELETING NOTES : ---------------------------------

    @PutMapping("/undo/{id}")
    public ResponseEntity<?> undoDelete(
            @PathVariable("id") Long noteId,
            @RequestHeader("Authorization") String tokenHeader
    ){
        if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Unauthorized Token : Invalid Token or Missing Token");
        }

//        Checking the Expiration Date
        String token = tokenHeader.substring(7);
        if (!jwtUtil.validateToken(token)){
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token has Expired or is Invalid");
        }

//        Extracting the Email and restoring the note (exceptions handled by GlobalExceptionHandler)
        String email  = jwtUtil.extractEmail(token);
        Note restoredNote = noteService.undoDeleteNote(noteId , email);
        return ResponseEntity.ok(restoredNote);
    }
}
