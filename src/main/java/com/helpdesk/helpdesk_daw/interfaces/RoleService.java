package com.helpdesk.helpdesk_daw.interfaces;


import com.helpdesk.helpdesk_daw.models.Role;

import java.util.Optional;

public interface RoleService {

    Optional<Role> findByName(String name);

    // Verificar si existe un rol con ese nombre
    boolean existsByName(String name);

    // Crear un nuevo rol
    Role saveRole(Role role);
}
