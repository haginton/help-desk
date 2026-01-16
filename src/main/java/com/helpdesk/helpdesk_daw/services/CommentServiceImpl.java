package com.helpdesk.helpdesk_daw.services;

import com.helpdesk.helpdesk_daw.interfaces.CommentService;
import com.helpdesk.helpdesk_daw.models.Comment;

import com.helpdesk.helpdesk_daw.repositories.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public Comment createComment(Comment comment) {
        return commentRepository.save(comment);
    }
}
