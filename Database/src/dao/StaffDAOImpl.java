package dao;

import database.DBConnection;
import model.Staff;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAOImpl implements StaffDAO {

    @Override
    public void addStaff(Staff staff) throws Exception {
        String sql = "INSERT INTO staff (full_name, employee_id, role, department, status, password_hash) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, staff.getFullName());
            ps.setString(2, staff.getEmployeeId());
            ps.setString(3, staff.getRole());
            ps.setString(4, staff.getDepartment());
            ps.setString(5, staff.getStatus());
            ps.setString(6, staff.getPasswordHash());
            ps.executeUpdate();
        }
    }

    @Override
    public Staff getStaffById(int id) throws Exception {
        String sql = "SELECT * FROM staff WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapStaff(rs);
        }
        return null;
    }

    @Override
    public Staff getStaffByEmployeeId(String employeeId) throws Exception {
        String sql = "SELECT * FROM staff WHERE employee_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, employeeId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapStaff(rs);
        }
        return null;
    }

    @Override
    public List<Staff> getAllStaff() throws Exception {
        List<Staff> list = new ArrayList<>();
        String sql = "SELECT * FROM staff";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapStaff(rs));
        }
        return list;
    }

    @Override
    public void updateStaff(Staff staff) throws Exception {
        String sql = "UPDATE staff SET full_name=?, role=?, department=?, status=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, staff.getFullName());
            ps.setString(2, staff.getRole());
            ps.setString(3, staff.getDepartment());
            ps.setString(4, staff.getStatus());
            ps.setInt(5, staff.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteStaff(int id) throws Exception {
        String sql = "DELETE FROM staff WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public void updateStatus(int id, String status) throws Exception {
        String sql = "UPDATE staff SET status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    @Override
    public void incrementFailedAttempts(int id) throws Exception {
        String sql = "UPDATE staff SET failed_attempts = failed_attempts + 1 WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public void resetFailedAttempts(int id) throws Exception {
        String sql = "UPDATE staff SET failed_attempts = 0 WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public int getFailedAttempts(int id) throws Exception {
        String sql = "SELECT failed_attempts FROM staff WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("failed_attempts");
        }
        return 0;
    }

    private Staff mapStaff(ResultSet rs) throws SQLException {
        Staff s = new Staff();
        s.setId(rs.getInt("id"));
        s.setFullName(rs.getString("full_name"));
        s.setEmployeeId(rs.getString("employee_id"));
        s.setRole(rs.getString("role"));
        s.setDepartment(rs.getString("department"));
        s.setStatus(rs.getString("status"));
        s.setPasswordHash(rs.getString("password_hash"));
        return s;
    }
}