package service;

import dao.StaffDAO;
import dao.StaffDAOImpl;
import dao.IncidentDAO;
import dao.IncidentDAOImpl;
import model.Staff;
import model.Incident;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AuthService {

    private static final int MAX_FAILED_ATTEMPTS = 5;;
    private final StaffDAO staffDAO = new StaffDAOImpl();
    private final IncidentDAO incidentDAO = new IncidentDAOImpl();

    public Staff login(String employeeId, String password) throws Exception {
        Staff staff = staffDAO.getStaffByEmployeeId(employeeId);

        if (staff == null) {
            return null;
        }

        if (staff.getStatus().equals("LOCKED")) {
            throw new Exception("Account is locked due to multiple failed attempts. Contact your administrator.");
        }

        if (staff.getStatus().equals("SUSPENDED")) {
            throw new Exception("Account is suspended. Contact your administrator.");
        }

        if (!staff.getPasswordHash().equals(password)) {
            staffDAO.incrementFailedAttempts(staff.getId());
            int attempts = staffDAO.getFailedAttempts(staff.getId());

            if (attempts >= MAX_FAILED_ATTEMPTS) {
                staffDAO.updateStatus(staff.getId(), "LOCKED");
                createBruteForceIncident(staff);
                throw new Exception("Account locked after " + MAX_FAILED_ATTEMPTS + " failed attempts.");
            }

            throw new Exception("Invalid credentials. " + (MAX_FAILED_ATTEMPTS - attempts) + " attempt(s) remaining.");
        }

        staffDAO.resetFailedAttempts(staff.getId());
        return staff;
    }

    private void createBruteForceIncident(Staff staff) {
    try {
        String sql = "INSERT INTO incidents (staff_id, incident_type, severity, description, status) " +
                     "VALUES (?, 'BRUTE_FORCE', 'CRITICAL', ?, 'OPEN')";
        Connection conn = database.DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, staff.getId());
        ps.setString(2, "Account " + staff.getEmployeeId() + 
            " locked after " + MAX_FAILED_ATTEMPTS + 
            " consecutive failed login attempts.");
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    public void logout(int staffId) throws Exception {
        staffDAO.resetFailedAttempts(staffId);
    }
}