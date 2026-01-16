package com.helpdesk.helpdesk_daw.repositories;

import com.helpdesk.helpdesk_daw.models.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Integer> {

    // Obtener todas las incidencias abiertas ordenadas por urgencia descendente
    List<Incident> findByClosedFalseOrderByUrgencyDesc();

    // Obtener todas las incidencias cerradas
    List<Incident> findByClosedTrueOrderByIdDesc();

    // Obtener incidencias por estado (abierta/cerrada)
    List<Incident> findByClosed(Boolean closed);

}
