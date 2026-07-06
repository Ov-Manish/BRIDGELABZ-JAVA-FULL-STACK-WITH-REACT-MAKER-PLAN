package com.example.label_service.service;

import com.example.label_service.client.NoteClient;
import com.example.label_service.model.Label;
import com.example.label_service.model.NoteLabelMapping;
import com.example.label_service.repository.LableRespository;
import com.example.label_service.repository.NoteLabelMappingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LabelService {

    @Autowired
    private LableRespository labelRepository;

    @Autowired
    private NoteLabelMappingRepository mappingRepository;

    @Autowired
    private NoteClient noteClient;


    public String mapLabelToNote(Long noteId, Long labelId) {

        // 2. Reach over the network to verify the note ID
        ResponseEntity<Boolean> response = noteClient.checkNoteExists(noteId);
        Boolean noteExists = response.getBody();

        // 3. Gatekeeper verification: Block if note doesn't exist
        if (Boolean.FALSE.equals(noteExists)) {
            throw new RuntimeException("Validation Failed: Note with ID " + noteId + " does not exist in Note Service!");
        }

        // 4. Save to mapping table if validation passes cleanly
        NoteLabelMapping mapping = new NoteLabelMapping();
        mapping.setNoteId(noteId);
        mapping.setLabelId(labelId);
        mappingRepository.save(mapping);

        return "Label successfully linked to note!";
    }

    // ➕ 1. Create a brand new label for a user
    public Label createLabel(String name, String userEmail) {
        if (labelRepository.existsByNameAndUserEmail(name, userEmail)) {
            throw new RuntimeException("Label with name '" + name + "' already exists!");
        }
        Label label = new Label();
        label.setName(name);
        label.setUserEmail(userEmail);
        return labelRepository.save(label);
    }

    // 🔍 2. Get all labels created by a specific user
    public List<Label> getLabelsByUser(String userEmail) {
        return labelRepository.findByUserEmail(userEmail);
    }

    // 🔗 3. Link a Note ID to a Label ID (The Mapping Action)
    public String addLabelToNote(Long noteId, Long labelId, String userEmail) {
        // Validation: Ensure this label actually belongs to the logged-in user
        labelRepository.findByIdAndUserEmail(labelId, userEmail)
                .orElseThrow(() -> new RuntimeException("Label not found or unauthorized!"));

        // Validation: Avoid creating duplicate mappings
        if (mappingRepository.existsByNoteIdAndLabelId(noteId, labelId)) {
            return "Note is already tagged with this label.";
        }

        NoteLabelMapping mapping = new NoteLabelMapping();
        mapping.setNoteId(noteId);
        mapping.setLabelId(labelId);
        mappingRepository.save(mapping);

        return "Label successfully linked to note!";
    }

    // ❌ 4. Remove a label from a note (Break the link)
    @Transactional
    public String removeLabelFromNote(Long noteId, Long labelId, String userEmail) {
        // Validation check first
        labelRepository.findByIdAndUserEmail(labelId, userEmail)
                .orElseThrow(() -> new RuntimeException("Label not found or unauthorized!"));

        mappingRepository.deleteByNoteIdAndLabelId(noteId, labelId);
        return "Label successfully removed from note.";
    }

    // 🔍 5. Fetch all actual Label objects attached to a specific Note ID
    public List<Label> getLabelsByNoteId(Long noteId) {
        // Find all mapping entries for this note
        List<NoteLabelMapping> mappings = mappingRepository.findByNoteId(noteId);

        // Map those entry IDs to their corresponding full Label details from the labels table
        return mappings.stream()
                .map(mapping -> labelRepository.findById(mapping.getLabelId()).orElse(null))
                .filter(label -> label != null)
                .collect(Collectors.toList());
    }
}
