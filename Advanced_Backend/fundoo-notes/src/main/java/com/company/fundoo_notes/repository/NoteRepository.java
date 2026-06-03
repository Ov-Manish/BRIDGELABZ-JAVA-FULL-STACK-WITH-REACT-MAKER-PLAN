package com.company.fundoo_notes.repository;


import com.company.fundoo_notes.entity.Note;
import com.company.fundoo_notes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    // Get all notes for a user by state
    List<Note> findByUserAndState(User user, String state);

    // Get all active + pinned notes for a user
    List<Note> findByUserAndStateIn(User user, List<String> states);

    // Custom JPQL query for search
    // JPQL uses entity/field names, not table/column names
    @Query("SELECT n FROM Note n WHERE n.user = :user " +
            "AND (LOWER(n.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(n.content) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND n.state = 'ACTIVE'")
    List<Note> searchNotes(@Param("user") User user,
                           @Param("keyword") String keyword);

    Optional<Note> findByIdAndUser(Long id, User user);

    // Find pinned notes
    List<Note> findByUserAndPinnedTrue(User user);
}