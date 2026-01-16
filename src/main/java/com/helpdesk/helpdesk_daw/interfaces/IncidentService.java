package com.helpdesk.helpdesk_daw.interfaces;

import com.helpdesk.helpdesk_daw.models.Incident;

import java.util.List;
import java.util.Optional;

public interface IncidentService {

    // Crear una nueva incidencia
    Incident createIncident(Incident incident);

    // Obtener todas las incidencias abiertas
    List<Incident> getOpenIncidents();

    // Obtener una incidencia por ID
    Optional<Incident> getIncidentById(Integer id);

    // Obtener todas las incidencias cerradas
    List<Incident> getClosedIncidents();

    // Cerrar una incidencia
    Incident closeIncident(Integer id);

    // Reabrir una incidencia
    Incident reopenIncident(Integer id);
}
