package com.helpdesk.helpdesk_daw.services;

import com.helpdesk.helpdesk_daw.exception.NotFoundIncidentException;
import com.helpdesk.helpdesk_daw.interfaces.IncidentService;
import com.helpdesk.helpdesk_daw.models.Incident;

import com.helpdesk.helpdesk_daw.repositories.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class IncidentServiceImpl implements IncidentService {

    @Autowired
    private IncidentRepository incidentRepository;

    @Override
    public Incident createIncident(Incident incident) {
        incident.setClosed(false); // Asegurar que inicie abierta
        return incidentRepository.save(incident);
    }

    @Override
    public List<Incident> getOpenIncidents() {
        return incidentRepository.findByClosedFalseOrderByUrgencyDesc();
    }

    @Override
    public Optional<Incident> getIncidentById(Integer id) {
        return incidentRepository.findById(id);
    }

    @Override
    public List<Incident> getClosedIncidents() {
        return incidentRepository.findByClosedTrueOrderByIdDesc();
    }

    @Override
    public Incident closeIncident(Integer id) {

        Incident incidentFound = incidentRepository.findById(id)
                .orElseThrow(() -> new NotFoundIncidentException(String.valueOf(id)));
        incidentFound.setClosed(true);
        return incidentRepository.save(incidentFound);
    }

    @Override
    public Incident reopenIncident(Integer id) {
        Incident incidentFound = incidentRepository.findById(id)
                .orElseThrow(() -> new NotFoundIncidentException(String.valueOf(id)));
        incidentFound.setClosed(false);
        return incidentRepository.save(incidentFound);
    }

}
