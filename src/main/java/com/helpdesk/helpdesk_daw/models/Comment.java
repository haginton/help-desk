package com.helpdesk.helpdesk_daw.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El mensaje no puede estar vacío")
    @Size(min = 1, max = 150, message = "El mensaje debe tener entre 1 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String message;

    @NotBlank(message = "El email no puede estar vacio")
    @Email
    @Column(nullable = false)
    private String author;

    @ManyToOne
    @JoinColumn(name = "id_incident")
    @JsonIgnore
    private Incident incident;

    public Comment() {
    }

    public Comment(String message, String author) {
        this.message = message;
        this.author = author;
    }

    public Comment(String message, String author, Incident incident) {
        this.message = message;
        this.author = author;
        this.incident = incident;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank(message = "El mensaje no puede estar vacío") @Size(min = 1, max = 150) String getMessage() {
        return message;
    }

    public void setMessage(@NotBlank(message = "El mensaje no puede estar vacío") @Size(min = 1, max = 150) String message) {
        this.message = message;
    }

    public @NotBlank(message = "El email no puede estar vacio") @Email String getAuthor() {
        return author;
    }

    public void setAuthor(@NotBlank(message = "El email no puede estar vacio") @Email String author) {
        this.author = author;
    }

    public Incident getIncident() {
        return incident;
    }

    public void setIncident(Incident incident) {
        this.incident = incident;
    }
}
