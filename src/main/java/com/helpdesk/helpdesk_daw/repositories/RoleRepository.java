package com.helpdesk.helpdesk_daw.repositories;

import com.helpdesk.helpdesk_daw.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    // Buscar un rol por su nombre
    Optional<Role> findByName(String name);

    // Verificar si existe un rol con ese nombre
    boolean existsByName(String name);
}
