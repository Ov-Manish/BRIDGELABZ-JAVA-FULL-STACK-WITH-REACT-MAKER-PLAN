package com.company.fundoo_notes.service.impl;

import com.company.fundoo_notes.dto.label.LabelRequestDTO;
import com.company.fundoo_notes.dto.label.LabelResponseDTO;
import com.company.fundoo_notes.entity.Label;
import com.company.fundoo_notes.entity.User;
import com.company.fundoo_notes.exception.NoteNotFoundException;
import com.company.fundoo_notes.repository.LabelRepository;
import com.company.fundoo_notes.service.LabelService;
import com.company.fundoo_notes.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LabelServiceImpl implements LabelService {

    private final LabelRepository labelRepository;
    private final SecurityUtils securityUtils;

    @Override
    @Transactional
    public LabelResponseDTO createLabel(LabelRequestDTO requestDTO) {
        User currentUser = securityUtils.getCurrentUser();

        Label label = Label.builder()
                .name(requestDTO.getName())
                .color(requestDTO.getColor() != null
                        ? requestDTO.getColor() : "#FFFFFF")
                .user(currentUser)
                .build();

        return mapToDTO(labelRepository.save(label));
    }

    @Override
    public List<LabelResponseDTO> getAllLabels() {
        User currentUser = securityUtils.getCurrentUser();
        return labelRepository.findByUser(currentUser)
                .stream().map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public LabelResponseDTO updateLabel(Long id, LabelRequestDTO requestDTO) {
        User currentUser = securityUtils.getCurrentUser();
        Label label = labelRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));

        label.setName(requestDTO.getName());
        if (requestDTO.getColor() != null) label.setColor(requestDTO.getColor());

        return mapToDTO(labelRepository.save(label));
    }

    @Override
    @Transactional
    public void deleteLabel(Long id) {
        User currentUser = securityUtils.getCurrentUser();
        Label label = labelRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new NoteNotFoundException(id));
        labelRepository.delete(label);
    }

    private LabelResponseDTO mapToDTO(Label label) {
        return LabelResponseDTO.builder()
                .id(label.getId())
                .name(label.getName())
                .color(label.getColor())
                .build();
    }
}