package com.helpdesk.helpdesk_daw.controllers.api;

import com.helpdesk.helpdesk_daw.dto.CommentDto;
import com.helpdesk.helpdesk_daw.interfaces.CommentService;
import com.helpdesk.helpdesk_daw.interfaces.IncidentService;
import com.helpdesk.helpdesk_daw.models.Comment;
import com.helpdesk.helpdesk_daw.models.Incident;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/comment")
public class CommentControllerApi {

    @Autowired
    private CommentService commentService;

    @Autowired
    private IncidentService incidentService;

    @PostMapping
    public ResponseEntity<Comment> createComment(@RequestBody CommentDto commentDto){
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
