package com.helpdesk.helpdesk_daw.interfaces;

import com.helpdesk.helpdesk_daw.models.User;

import java.util.Optional;

/**
 * Interface que define las operaciones de negocio para Usuarios
 */
public interface UserService {

    // Buscar usuario por email
    Optional<User> findByEmail(String email);

    // Guardar usuario
    User saveUser(User user);
}
