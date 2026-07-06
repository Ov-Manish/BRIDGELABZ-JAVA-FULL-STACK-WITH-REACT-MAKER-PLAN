package com.example.search_service.service;

import com.example.search_service.client.NoteClient;
import com.example.search_service.dto.NoteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {

    @Autowired
    private NoteClient noteClient;

    public List<NoteDTO> searchNotesByKeyword(String keyword, String token) {
        // 1. Fetch all notes belonging to the logged-in user over the network
        List<NoteDTO> allUserNotes = noteClient.getUserNotes(token).getBody();

        if (allUserNotes == null || allUserNotes.isEmpty()) {
            return List.of();
        }

        // 2. If no keyword is provided, return all notes
        if (keyword == null || keyword.trim().isEmpty()) {
            return allUserNotes;
        }

        String lowerKeyword = keyword.toLowerCase();

        // 3. Filter notes where title or description matches the keyword
        return allUserNotes.stream()
                .filter(note -> (note.getTitle() != null && note.getTitle().toLowerCase().contains(lowerKeyword)) ||
                        (note.getDescription() != null && note.getDescription().toLowerCase().contains(lowerKeyword)))
                .collect(Collectors.toList());
    }
}