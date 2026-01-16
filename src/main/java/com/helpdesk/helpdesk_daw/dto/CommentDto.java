package com.helpdesk.helpdesk_daw.dto;

public class CommentDto {

    private String message;
    private String author;
    private Integer idIncident;

    public CommentDto() {
    }

    public CommentDto(String message, String author, Integer idIncident) {
        this.message = message;
        this.author = author;
        this.idIncident = idIncident;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getIdIncident() {
        return idIncident;
    }

    public void setIdIncident(Integer idIncident) {
        this.idIncident = idIncident;
    }
}
