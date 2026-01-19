package com.helpdesk.helpdesk_daw.controllers.api;

import com.helpdesk.helpdesk_daw.dto.CommentDto;
import com.helpdesk.helpdesk_daw.interfaces.CommentService;
import com.helpdesk.helpdesk_daw.interfaces.IncidentService;
import com.helpdesk.helpdesk_daw.models.Comment;
import com.helpdesk.helpdesk_daw.models.Incident;
import com.helpdesk.helpdesk_daw.security.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/comment")
public class CommentControllerApi {

    @Autowired
    private CommentService commentService;

    @Autowired
    private IncidentService incidentService;

    @Autowired
    private AuthService authService;

    @PostMapping
    public ResponseEntity<?> createComment(@RequestBody CommentDto commentDto,
                                                 Authentication authentication){

        // Verificar que sea REVISOR
        if (!authService.isRevisor(authentication)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "error", "Acceso denegado",
                            "message", "Solo los revisores pueden crear comentarios"
                    ));
        }

        Optional<Incident> incidentFound = incidentService.getIncidentById(commentDto.getIdIncident());

        if (incidentFound.isPresent()){
            Comment comment = new Comment(commentDto.getMessage(), commentDto.getAuthor(), incidentFound.get());
            Comment commentCreated = commentService.createComment(comment);
            return ResponseEntity.ok(commentCreated);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
