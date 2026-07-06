package com.example.label_service.repository;




import com.example.label_service.model.NoteLabelMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoteLabelMappingRepository extends JpaRepository<NoteLabelMapping, Long> {

    // Find all labels attached to a specific note
    List<NoteLabelMapping> findByNoteId(Long noteId);

    // Find all note associations for a specific label (useful if a label is deleted)
    List<NoteLabelMapping> findByLabelId(Long labelId);

    // Check if a specific note is already tagged with a specific label
    boolean existsByNoteIdAndLabelId(Long noteId, Long labelId);

    // Remove a single tag from a note
    void deleteByNoteIdAndLabelId(Long noteId, Long labelId);
}
