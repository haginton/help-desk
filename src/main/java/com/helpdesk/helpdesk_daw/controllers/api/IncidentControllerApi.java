package com.helpdesk.helpdesk_daw.controllers.api;

import com.helpdesk.helpdesk_daw.dto.CommentDto;
import com.helpdesk.helpdesk_daw.dto.IncidentDto;
import com.helpdesk.helpdesk_daw.interfaces.IncidentService;
import com.helpdesk.helpdesk_daw.models.Comment;
import com.helpdesk.helpdesk_daw.models.Incident;
import com.helpdesk.helpdesk_daw.security.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/incident")
public class IncidentControllerApi {

    @Autowired
    private IncidentService incidentService;

    @Autowired
    private AuthService authService;

    @GetMapping("/open")
    public ResponseEntity<List<Incident>> allInstancesOpen(Authentication authentication){
        // Verificar que el usuario esté autenticado (Spring Security ya lo hace)
        // Ambos roles (REVISOR y SUPERVISOR) pueden acceder
        return ResponseEntity.ok(incidentService.getOpenIncidents());
    }

    @GetMapping("/closed")
    public ResponseEntity<?> allInstancesClosed(Authentication authentication){
        // Verificar que sea SUPERVISOR
        if(!authService.isSupervisor(authentication)){
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "error", "Acceso denegado",
                            "message", "Solo los supervisores pueden ver incidencias cerradas"
                            )
                    );
        }
        return ResponseEntity.ok(incidentService.getClosedIncidents());
    }

    @PostMapping
    public ResponseEntity<Incident> createIncident(@RequestBody IncidentDto incidentDto,
                                                   Authentication authentication){

        // Todos los usuarios autenticados pueden crear incidencias
        Incident incident = new Incident(
                incidentDto.getTitle(),
                incidentDto.getDescription(),
                incidentDto.getUrgency(),
                incidentDto.getClosed()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(incidentService.createIncident(incident));
    }

    @PatchMapping("/closeIncident/{id}")
    public ResponseEntity<?> closeIncident(@PathVariable Integer id,
                                                  Authentication authentication){
        // Verificar que sea SUPERVISOR
        if (!authService.isSupervisor(authentication)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "error", "Acceso denegado",
                            "message", "Solo los supervisores pueden cerrar incidencias"
                    ));
        }
        return ResponseEntity.ok(incidentService.closeIncident(id));
    }

    @PatchMapping("/reopenIncident/{id}")
    public ResponseEntity<?> reopenIncident(@PathVariable Integer id,
                                                   Authentication authentication){

        // Verificar que sea SUPERVISOR
        if (!authService.isSupervisor(authentication)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "error", "Acceso denegado",
                            "message", "Solo los supervisores pueden reabrir incidencias"
                    ));
        }

        return ResponseEntity.ok(incidentService.reopenIncident(id));
    }
}
