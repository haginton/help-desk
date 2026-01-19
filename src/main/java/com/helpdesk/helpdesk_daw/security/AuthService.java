package com.helpdesk.helpdesk_daw.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

/**
 * Servicio helper para verificar roles de usuarios autenticados
 * Usado en los controladores para aplicar restricciones
 */
@Service
public class AuthService {

    /**
     * Verifica si el usuario tiene un rol específico
     */
    public boolean hasRole(Authentication authentication, String roleName) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(authority -> authority.equals("ROLE_" + roleName));
    }

    /**
     * Verifica si el usuario es SUPERVISOR
     */
    public boolean isSupervisor(Authentication authentication) {
        return hasRole(authentication, "SUPERVISOR");
    }

    /**
     * Verifica si el usuario es REVISOR
     */
    public boolean isRevisor(Authentication authentication) {
        return hasRole(authentication, "REVISOR");
    }

    /**
     * Obtiene el email del usuario autenticado
     */
    public String getAuthenticatedUserEmail(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }
        return authentication.getName(); // El username es el email
    }
}
