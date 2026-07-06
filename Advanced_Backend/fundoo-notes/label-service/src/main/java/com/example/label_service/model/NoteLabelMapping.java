package com.example.label_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "note_label_mappings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoteLabelMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // References the Note ID from the Notes-Service database
    @Column(nullable = false)
    private Long noteId;

    // References the Label ID from this service's database
    @Column(nullable = false)
    private Long labelId;
}