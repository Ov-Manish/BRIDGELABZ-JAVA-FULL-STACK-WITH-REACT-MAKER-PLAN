package com.fundoo.notes.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "notes")
@Data
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    // This connects the note to the user who made it using their verified email from the JWT
    private String userEmail;

    private boolean isDeleted = false;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    @PrePersist // this will automatically sets the time before the note is saved in the databse
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

//    This method automatically update the time whenever the NOTES will be updated
    @PreUpdate
    protected void  onUpdate(){
        this.updatedAt = LocalDateTime.now();
}

}
