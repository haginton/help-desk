package com.helpdesk.helpdesk_daw.interfaces;

import com.helpdesk.helpdesk_daw.models.Comment;

public interface CommentService {

    // Crear un nuevo comentario
    Comment createComment(Comment comment);
}
