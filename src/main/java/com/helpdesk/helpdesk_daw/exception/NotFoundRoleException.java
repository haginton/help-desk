package com.helpdesk.helpdesk_daw.exception;

public class NotFoundRoleException extends RuntimeException{

    public NotFoundRoleException(String role) {
        super("Rol " + role + " no encontrado");
    }
}
