package dao;

import database.DBConnection;
import model.Incident;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IncidentDAOImpl implements IncidentDAO {

    @Override
    public void createIncident(Incident incident) throws Exception {
        String sql = "INSERT INTO incidents (staff_id, session_id, incident_type, severity, description, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, incident.getStaffId());
            ps.setInt(2, incident.getSessionId());
            ps.setString(3, incident.getIncidentType());
            ps.setString(4, incident.getSeverity());
            ps.setString(5, incident.getDescription());
            ps.setString(6, incident.getStatus());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Incident> getAllIncidents() throws Exception {
        List<Incident> list = new ArrayList<>();
        String sql = "SELECT * FROM incidents ORDER BY created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapIncident(rs));
        }
        return list;
    }

    @Override
    public List<Incident> getOpenIncidents() throws Exception {
        List<Incident> list = new ArrayList<>();
        String sql = "SELECT * FROM incidents WHERE status = 'OPEN' ORDER BY created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapIncident(rs));
        }
        return list;
    }

    @Override
    public Incident getIncidentById(int id) throws Exception {
        String sql = "SELECT * FROM incidents WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapIncident(rs);
        }
        return null;
    }

    @Override
    public void updateIncidentStatus(int id, String status) throws Exception {
        String sql = "UPDATE incidents SET status = ?, resolved_at = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setTimestamp(2, status.equals("RESOLVED") ? 
                new Timestamp(System.currentTimeMillis()) : null);
            ps.setInt(3, id);
            ps.executeUpdate();
        }
    }

    @Override
    public int countOpenIncidents() throws Exception {
        String sql = "SELECT COUNT(*) FROM incidents WHERE status = 'OPEN'";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    private Incident mapIncident(ResultSet rs) throws SQLException {
        Incident i = new Incident();
        i.setId(rs.getInt("id"));
        i.setStaffId(rs.getInt("staff_id"));
        i.setSessionId(rs.getInt("session_id"));
        i.setIncidentType(rs.getString("incident_type"));
        i.setSeverity(rs.getString("severity"));
        i.setDescription(rs.getString("description"));
        i.setStatus(rs.getString("status"));
        i.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return i;
    }
}