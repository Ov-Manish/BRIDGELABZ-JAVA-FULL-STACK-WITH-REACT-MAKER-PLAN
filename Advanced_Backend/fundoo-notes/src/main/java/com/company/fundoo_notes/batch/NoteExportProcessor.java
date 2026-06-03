package com.company.fundoo_notes.batch;

import com.company.fundoo_notes.dto.note.NoteResponseDTO;
import com.company.fundoo_notes.entity.Note;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.util.Collections;

// Processor converts Note entity → NoteResponseDTO
// Part of Spring Batch Read → Process → Write pipeline
@Component
public class NoteExportProcessor implements ItemProcessor<Note, NoteResponseDTO> {

    @Override
    public NoteResponseDTO process(Note note) throws Exception {
        return NoteResponseDTO.builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .state(note.getState())
                .pinned(note.isPinned())
                .color(note.getColor())
                .createdAt(note.getCreatedAt())
                .updatedAt(note.getUpdatedAt())
                .labelNames(Collections.emptyList())
                .build();
    }
}