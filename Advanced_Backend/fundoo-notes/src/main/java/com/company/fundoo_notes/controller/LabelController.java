package com.company.fundoo_notes.controller;

import com.company.fundoo_notes.constants.AppConstants;
import com.company.fundoo_notes.dto.ApiResponseDTO;
import com.company.fundoo_notes.dto.label.LabelRequestDTO;
import com.company.fundoo_notes.dto.label.LabelResponseDTO;
import com.company.fundoo_notes.service.LabelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.LABELS_BASE)
@RequiredArgsConstructor
public class LabelController {

    private final LabelService labelService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<LabelResponseDTO>> createLabel(
            @Valid @RequestBody LabelRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(AppConstants.LABEL_CREATED,
                        labelService.createLabel(requestDTO)));
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<LabelResponseDTO>>> getAllLabels() {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_FETCHED, labelService.getAllLabels()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<LabelResponseDTO>> updateLabel(
            @PathVariable Long id,
            @Valid @RequestBody LabelRequestDTO requestDTO) {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_UPDATED, labelService.updateLabel(id, requestDTO)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> deleteLabel(
            @PathVariable Long id) {
        labelService.deleteLabel(id);
        return ResponseEntity.ok(ApiResponseDTO.success(AppConstants.NOTE_DELETED));
    }
}