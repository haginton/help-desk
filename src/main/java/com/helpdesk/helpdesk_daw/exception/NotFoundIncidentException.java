package com.helpdesk.helpdesk_daw.exception;

public class NotFoundIncidentException extends RuntimeException{

    public NotFoundIncidentException(String idIncident) {
        super("La incidencian con id " + idIncident + " no encontrada");
    }
}
