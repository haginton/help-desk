package com.helpdesk.helpdesk_daw.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

public class IncidentDto {

    private String title;
    private String description;
    private Integer urgency;
    private Boolean closed;

    public IncidentDto() {
    }

    public IncidentDto(String title, String description, Integer urgency, Boolean closed) {
        this.title = title;
        this.description = description;
        this.urgency = urgency;
        this.closed = closed;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getUrgency() {
        return urgency;
    }

    public void setUrgency(Integer urgency) {
        this.urgency = urgency;
    }

    public Boolean getClosed() {
        return closed;
    }

    public void setClosed(Boolean closed) {
        this.closed = closed;
    }
}
