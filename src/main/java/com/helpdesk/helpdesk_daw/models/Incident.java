package com.helpdesk.helpdesk_daw.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "incidences")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El titulo es obligatorio")
    @Size(min = 3, max = 100, message = "La titulo debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String title;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 200, message = "La descripción debe tener entre 5 y 200 caracteres")
    @Column(nullable = false, length = 200)
    private String description;

    @NotNull(message = "La urgencia no puede estar vacia")
    @Min(value = 1, message = "El valor de urgencia minimo es 1")
    @Max(value = 5, message = "El valor de urgencia maximo es 5")
    @Column(nullable = false)
    private Integer urgency;

    @NotNull(message = "Indique el estado")
    @Column(nullable = false)
    private Boolean closed;

    @OneToMany(mappedBy = "incident", cascade = CascadeType.ALL)
    private List<Comment> comments = new ArrayList<>();

    public Incident() {
    }

    public Incident(String title, String description, Integer urgency, Boolean closed) {
        this.title = title;
        this.description = description;
        this.urgency = urgency;
        this.closed = closed;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public @NotBlank(message = "El titulo es obligatorio") @Size(min = 3, max = 100, message = "La titulo debe tener entre 3 y 100 caracteres") String getTitle() {
        return title;
    }

    public void setTitle(@NotBlank(message = "El titulo es obligatorio") @Size(min = 3, max = 100, message = "La titulo debe tener entre 3 y 100 caracteres") String title) {
        this.title = title;
    }

    public @NotBlank(message = "La descripción es obligatoria") @Size(min = 5, max = 200, message = "La descripción debe tener entre 5 y 200 caracteres") String getDescription() {
        return description;
    }

    public void setDescription(@NotBlank(message = "La descripción es obligatoria") @Size(min = 5, max = 200, message = "La descripción debe tener entre 5 y 200 caracteres") String description) {
        this.description = description;
    }

    public @NotNull(message = "La urgencia no puede estar vacia") @Min(value = 1, message = "El valor de urgencia minimo es 1") @Max(value = 5, message = "El valor de urgencia maximo es 5") Integer getUrgency() {
        return urgency;
    }

    public void setUrgency(@NotNull(message = "La urgencia no puede estar vacia") @Min(value = 1, message = "El valor de urgencia minimo es 1") @Max(value = 5, message = "El valor de urgencia maximo es 5") Integer urgency) {
        this.urgency = urgency;
    }

    public @NotNull(message = "Indique el estado") Boolean getClosed() {
        return closed;
    }

    public void setClosed(@NotNull(message = "Indique el estado") Boolean closed) {
        this.closed = closed;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }
}
