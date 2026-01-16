package com.helpdesk.helpdesk_daw.controllers.api;

import com.helpdesk.helpdesk_daw.dto.CommentDto;
import com.helpdesk.helpdesk_daw.dto.IncidentDto;
import com.helpdesk.helpdesk_daw.interfaces.IncidentService;
import com.helpdesk.helpdesk_daw.models.Comment;
import com.helpdesk.helpdesk_daw.models.Incident;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/incident")
public class IncidentControllerApi {

    @Autowired
    private IncidentService incidentService;

    @GetMapping("/open")
    public ResponseEntity<List<Incident>> allInstancesOpen(){
        return ResponseEntity.ok(incidentService.getOpenIncidents());
    }

    @GetMapping("/closed")
    public ResponseEntity<List<Incident>> allInstancesClosed(){
        return ResponseEntity.ok(incidentService.getClosedIncidents());
    }

    @PostMapping
    public ResponseEntity<Incident> createIncident(@RequestBody IncidentDto incidentDto){
        Incident incident = new Incident(
                incidentDto.getTitle(),
                incidentDto.getDescription(),
                incidentDto.getUrgency(),
                incidentDto.getClosed()
        );

        return ResponseEntity.ok(incidentService.createIncident(incident));
    }

    @PatchMapping("/closeIncident/{id}")
    public ResponseEntity<Incident> closeIncident(@PathVariable Integer id){
        return ResponseEntity.ok(incidentService.closeIncident(id));
    }

    @PatchMapping("/reopenIncident/{id}")
    public ResponseEntity<Incident> reopenIncident(@PathVariable Integer id){
        return ResponseEntity.ok(incidentService.reopenIncident(id));
    }
}
