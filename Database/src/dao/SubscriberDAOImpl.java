package dao;

import database.DBConnection;
import model.Subscriber;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubscriberDAOImpl implements SubscriberDAO {

    @Override
    public void addSubscriber(Subscriber subscriber) throws Exception {
        String sql = "INSERT INTO subscribers (full_name, phone_number, id_number, account_type, is_high_value, mpesa_linked, previous_owner_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, subscriber.getFullName());
            ps.setString(2, subscriber.getPhoneNumber());
            ps.setString(3, subscriber.getIdNumber());
            ps.setString(4, subscriber.getAccountType());
            ps.setBoolean(5, subscriber.isHighValue());
            ps.setBoolean(6, subscriber.isMpesaLinked());
            if (subscriber.getPreviousOwnerId() == 0) {
                ps.setNull(7, Types.INTEGER);
            } else {
                ps.setInt(7, subscriber.getPreviousOwnerId());
            }
            ps.executeUpdate();
        }
    }

    @Override
    public Subscriber getSubscriberById(int id) throws Exception {
        String sql = "SELECT * FROM subscribers WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapSubscriber(rs);
        }
        return null;
    }

    @Override
    public Subscriber getSubscriberByPhone(String phoneNumber) throws Exception {
        String sql = "SELECT * FROM subscribers WHERE phone_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phoneNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapSubscriber(rs);
        }
        return null;
    }

    @Override
    public List<Subscriber> getAllSubscribers() throws Exception {
        List<Subscriber> list = new ArrayList<>();
        String sql = "SELECT * FROM subscribers";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapSubscriber(rs));
        }
        return list;
    }

    @Override
    public void updateSubscriber(Subscriber subscriber) throws Exception {
        String sql = "UPDATE subscribers SET full_name=?, phone_number=?, account_type=?, is_high_value=?, mpesa_linked=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, subscriber.getFullName());
            ps.setString(2, subscriber.getPhoneNumber());
            ps.setString(3, subscriber.getAccountType());
            ps.setBoolean(4, subscriber.isHighValue());
            ps.setBoolean(5, subscriber.isMpesaLinked());
            ps.setInt(6, subscriber.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteSubscriber(int id) throws Exception {
        String sql = "DELETE FROM subscribers WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Subscriber> getHighValueSubscribers() throws Exception {
        List<Subscriber> list = new ArrayList<>();
        String sql = "SELECT * FROM subscribers WHERE is_high_value = true";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapSubscriber(rs));
        }
        return list;
    }

    @Override
    public boolean isGhostSubscriber(String phoneNumber, String idNumber) throws Exception {
        String sql = "SELECT COUNT(*) FROM subscribers WHERE phone_number = ? AND id_number != ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phoneNumber);
            ps.setString(2, idNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        }
        return false;
    }

    private Subscriber mapSubscriber(ResultSet rs) throws SQLException {
        Subscriber s = new Subscriber();
        s.setId(rs.getInt("id"));
        s.setFullName(rs.getString("full_name"));
        s.setPhoneNumber(rs.getString("phone_number"));
        s.setIdNumber(rs.getString("id_number"));
        s.setAccountType(rs.getString("account_type"));
        s.setHighValue(rs.getBoolean("is_high_value"));
        s.setMpesaLinked(rs.getBoolean("mpesa_linked"));
        s.setPreviousOwnerId(rs.getInt("previous_owner_id"));
        return s;
    }
}