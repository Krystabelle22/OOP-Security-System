package dao;

import database.DBConnection;
import model.AccessLog;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccessLogDAOImpl implements AccessLogDAO {

    @Override
    public void logAccess(AccessLog accessLog) throws Exception {
        String sql = "INSERT INTO access_logs (staff_id, subscriber_id, session_id, action) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, accessLog.getStaffId());
            ps.setInt(2, accessLog.getSubscriberId());
            ps.setInt(3, accessLog.getSessionId());
            ps.setString(4, accessLog.getAction());
            ps.executeUpdate();
        }
    }

    @Override
    public List<AccessLog> getAllLogs() throws Exception {
        List<AccessLog> list = new ArrayList<>();
        String sql = "SELECT * FROM access_logs ORDER BY accessed_at DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapAccessLog(rs));
        }
        return list;
    }

    @Override
    public List<AccessLog> getLogsByStaffId(int staffId) throws Exception {
        List<AccessLog> list = new ArrayList<>();
        String sql = "SELECT * FROM access_logs WHERE staff_id = ? ORDER BY accessed_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, staffId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapAccessLog(rs));
        }
        return list;
    }

    @Override
    public List<AccessLog> getLogsBySessionId(int sessionId) throws Exception {
        List<AccessLog> list = new ArrayList<>();
        String sql = "SELECT * FROM access_logs WHERE session_id = ? ORDER BY accessed_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sessionId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapAccessLog(rs));
        }
        return list;
    }

    @Override
    public int countAccessByStaffInLastMinutes(int staffId, int minutes) throws Exception {
        String sql = "SELECT COUNT(*) FROM access_logs WHERE staff_id = ? AND accessed_at >= NOW() - INTERVAL '" + minutes + " minutes'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, staffId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    private AccessLog mapAccessLog(ResultSet rs) throws SQLException {
        AccessLog log = new AccessLog();
        log.setId(rs.getInt("id"));
        log.setStaffId(rs.getInt("staff_id"));
        log.setSubscriberId(rs.getInt("subscriber_id"));
        log.setSessionId(rs.getInt("session_id"));
        log.setAction(rs.getString("action"));
        log.setAccessedAt(rs.getTimestamp("accessed_at").toLocalDateTime());
        return log;
    }
}