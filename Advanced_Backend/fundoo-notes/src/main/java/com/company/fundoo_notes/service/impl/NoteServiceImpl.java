package com.company.fundoo_notes.service.impl;

import com.company.fundoo_notes.constants.AppConstants;
import com.company.fundoo_notes.dto.note.NoteRequestDTO;
import com.company.fundoo_notes.dto.note.NoteResponseDTO;
import com.company.fundoo_notes.entity.Label;
import com.company.fundoo_notes.entity.Note;
import com.company.fundoo_notes.entity.User;
import com.company.fundoo_notes.exception.NoteNotFoundException;
import com.company.fundoo_notes.repository.LabelRepository;
import com.company.fundoo_notes.repository.NoteRepository;
import com.company.fundoo_notes.service.NoteService;
import com.company.fundoo_notes.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final LabelRepository labelRepository;
    private final SecurityUtils securityUtils;

    @Override
    @Transactional
    public NoteResponseDTO createNote(NoteRequestDTO requestDTO) {
        User currentUser = securityUtils.getCurrentUser();

        List<Label> labels = new ArrayList<>();
        if (requestDTO.getLabelIds() != null) {
            requestDTO.getLabelIds().forEach(labelId ->
                    labelRepository.findByIdAndUser(labelId, currentUser)
                            .ifPresent(labels::add));
        }

        Note note = Note.builder()
                .title(requestDTO.getTitle())
                .content(requestDTO.getContent())
                .color(requestDTO.getColor() != null
                        ? requestDTO.getColor() : "#FFFFFF")
                .state(AppConstants.STATE_ACTIVE)
                .user(currentUser)
                .labels(labels)
                .build();

        Note saved = noteRepository.save(note);
        return mapToResponseDTO(saved);
    }

    @Override
    public NoteResponseDTO getNoteById(Long id) {
        User currentUser = securityUtils.getCurrentUser();
        Note note = noteRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));
        return mapToResponseDTO(note);
    }

    @Override
    public List<NoteResponseDTO> getAllNotes() {
        User currentUser = securityUtils.getCurrentUser();
        return noteRepository
                .findByUserAndStateIn(currentUser,
                        List.of(AppConstants.STATE_ACTIVE,
                                AppConstants.STATE_PINNED))
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<NoteResponseDTO> getPinnedNotes() {
        User currentUser = securityUtils.getCurrentUser();
        return noteRepository.findByUserAndPinnedTrue(currentUser)
                .stream().map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<NoteResponseDTO> getArchivedNotes() {
        User currentUser = securityUtils.getCurrentUser();
        return noteRepository
                .findByUserAndState(currentUser, AppConstants.STATE_ARCHIVED)
                .stream().map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<NoteResponseDTO> getTrashedNotes() {
        User currentUser = securityUtils.getCurrentUser();
        return noteRepository
                .findByUserAndState(currentUser, AppConstants.STATE_TRASHED)
                .stream().map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public NoteResponseDTO updateNote(Long id, NoteRequestDTO requestDTO) {
        User currentUser = securityUtils.getCurrentUser();
        Note note = noteRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));

        note.setTitle(requestDTO.getTitle());
        note.setContent(requestDTO.getContent());
        if (requestDTO.getColor() != null) note.setColor(requestDTO.getColor());
        note.setUpdatedAt(LocalDateTime.now());

        return mapToResponseDTO(noteRepository.save(note));
    }

    @Override
    @Transactional
    public NoteResponseDTO pinNote(Long id) {
        User currentUser = securityUtils.getCurrentUser();
        Note note = noteRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));
        note.setPinned(!note.isPinned()); // toggle
        note.setState(note.isPinned()
                ? AppConstants.STATE_PINNED : AppConstants.STATE_ACTIVE);
        return mapToResponseDTO(noteRepository.save(note));
    }

    @Override
    @Transactional
    public NoteResponseDTO archiveNote(Long id) {
        User currentUser = securityUtils.getCurrentUser();
        Note note = noteRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));
        note.setState(AppConstants.STATE_ARCHIVED);
        note.setPinned(false);
        return mapToResponseDTO(noteRepository.save(note));
    }

    @Override
    @Transactional
    public NoteResponseDTO trashNote(Long id) {
        User currentUser = securityUtils.getCurrentUser();
        Note note = noteRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));
        note.setState(AppConstants.STATE_TRASHED);
        note.setPinned(false);
        return mapToResponseDTO(noteRepository.save(note));
    }

    @Override
    @Transactional
    public NoteResponseDTO restoreNote(Long id) {
        User currentUser = securityUtils.getCurrentUser();
        Note note = noteRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));
        note.setState(AppConstants.STATE_ACTIVE);
        return mapToResponseDTO(noteRepository.save(note));
    }

    @Override
    @Transactional
    public void deleteNotePermanently(Long id) {
        User currentUser = securityUtils.getCurrentUser();
        Note note = noteRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));
        noteRepository.delete(note);
    }

    @Override
    public List<NoteResponseDTO> searchNotes(String keyword) {
        User currentUser = securityUtils.getCurrentUser();
        return noteRepository.searchNotes(currentUser, keyword)
                .stream().map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private NoteResponseDTO mapToResponseDTO(Note note) {
        List<String> labelNames = note.getLabels() != null
                ? note.getLabels().stream()
                .map(Label::getName)
                .collect(Collectors.toList())
                : new ArrayList<>();

        return NoteResponseDTO.builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .state(note.getState())
                .pinned(note.isPinned())
                .color(note.getColor())
                .createdAt(note.getCreatedAt())
                .updatedAt(note.getUpdatedAt())
                .labelNames(labelNames)
                .build();
    }
}