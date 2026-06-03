package com.company.fundoo_notes.service;

import com.company.fundoo_notes.dto.label.LabelRequestDTO;
import com.company.fundoo_notes.dto.label.LabelResponseDTO;

import java.util.List;

public interface LabelService {
    LabelResponseDTO createLabel(LabelRequestDTO requestDTO);
    List<LabelResponseDTO> getAllLabels();
    LabelResponseDTO updateLabel(Long id, LabelRequestDTO requestDTO);
    void deleteLabel(Long id);
}
