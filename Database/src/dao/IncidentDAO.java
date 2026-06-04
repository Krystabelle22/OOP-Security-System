package dao;

import model.Incident;
import java.util.List;

public interface IncidentDAO {
    
    void createIncident(Incident incident) throws Exception;
    List<Incident> getAllIncidents() throws Exception;
    List<Incident> getOpenIncidents() throws Exception;
    Incident getIncidentById(int id) throws Exception;
    void updateIncidentStatus(int id, String status) throws Exception;
    int countOpenIncidents() throws Exception;
}