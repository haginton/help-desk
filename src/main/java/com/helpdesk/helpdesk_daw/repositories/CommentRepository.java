package com.helpdesk.helpdesk_daw.repositories;

import com.helpdesk.helpdesk_daw.models.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Obtener todos los comentarios de una incidencia específica
    List<Comment> findByIncidentId(Integer incidentId);

}
