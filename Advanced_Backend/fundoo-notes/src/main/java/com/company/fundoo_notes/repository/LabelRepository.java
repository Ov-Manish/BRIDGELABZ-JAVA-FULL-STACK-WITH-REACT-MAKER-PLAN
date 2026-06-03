package com.company.fundoo_notes.repository;


import com.company.fundoo_notes.entity.Label;
import com.company.fundoo_notes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LabelRepository extends JpaRepository<Label, Long> {

    List<Label> findByUser(User user);

    Optional<Label> findByIdAndUser(Long id, User user);

    boolean existsByNameAndUser(String name, User user);
}
