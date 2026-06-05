package service;

import dao.AccessLogDAO;
import dao.AccessLogDAOImpl;
import dao.IncidentDAO;
import dao.IncidentDAOImpl;
import dao.SubscriberDAO;
import dao.SubscriberDAOImpl;
import database.DBConnection;
import model.AccessLog;
import model.Incident;
import model.Subscriber;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FraudDetectionService {

    private static final int BULK_ACCESS_THRESHOLD = 5;
    private static final int BULK_ACCESS_WINDOW_MINUTES = 10;

    private final AccessLogDAO accessLogDAO = new AccessLogDAOImpl();
    private final IncidentDAO incidentDAO = new IncidentDAOImpl();
    private final SubscriberDAO subscriberDAO = new SubscriberDAOImpl();

    public void analyseAccessLog(AccessLog accessLog) throws Exception {
        detectBulkAccess(accessLog);
        detectAnomalousAction(accessLog);
        detectGhostSubscriber(accessLog);
        detectRecentSimSwap(accessLog);
    }

    private void detectBulkAccess(AccessLog accessLog) throws Exception {
        int count = accessLogDAO.countAccessByStaffInLastMinutes(
            accessLog.getStaffId(), BULK_ACCESS_WINDOW_MINUTES);

        if (count >= BULK_ACCESS_THRESHOLD) {
            Incident incident = new Incident();
            incident.setStaffId(accessLog.getStaffId());
            incident.setSessionId(accessLog.getSessionId());
            incident.setIncidentType("BULK_ACCESS");
            incident.setSeverity("HIGH");
            incident.setDescription("Staff ID " + accessLog.getStaffId() +
                " accessed " + count + " subscriber records within " +
                BULK_ACCESS_WINDOW_MINUTES + " minutes. Possible data exfiltration.");
            incident.setStatus("OPEN");
            incidentDAO.createIncident(incident);
        }
    }

    private void detectAnomalousAction(AccessLog accessLog) throws Exception {
        if (accessLog.getAction().equals("SIM_SWAP")) {
            Subscriber subscriber = subscriberDAO.getSubscriberById(
                accessLog.getSubscriberId());

            String severity = "MEDIUM";
            if (subscriber != null &&
                (subscriber.isHighValue() || subscriber.isMpesaLinked())) {
                severity = "CRITICAL";
            }

            Incident incident = new Incident();
            incident.setStaffId(accessLog.getStaffId());
            incident.setSessionId(accessLog.getSessionId());
            incident.setIncidentType("SIM_SWAP_FRAUD");
            incident.setSeverity(severity);
            incident.setDescription("SIM swap action performed on subscriber ID " +
                accessLog.getSubscriberId() + " by staff ID " +
                accessLog.getStaffId() + ". Flagged for review.");
            incident.setStatus("OPEN");
            incidentDAO.createIncident(incident);
        }
    }

    private void detectGhostSubscriber(AccessLog accessLog) throws Exception {
        Subscriber subscriber = subscriberDAO.getSubscriberById(
            accessLog.getSubscriberId());

        if (subscriber != null && subscriber.getPreviousOwnerId() != 0) {
            Incident incident = new Incident();
            incident.setStaffId(accessLog.getStaffId());
            incident.setSessionId(accessLog.getSessionId());
            incident.setIncidentType("GHOST_SUBSCRIBER");
            incident.setSeverity("MEDIUM");
            incident.setDescription("Subscriber " + subscriber.getPhoneNumber() +
                " has a previous owner record. Possible ghost subscriber — verify identity.");
            incident.setStatus("OPEN");
            incidentDAO.createIncident(incident);
        }
    }

    private void detectRecentSimSwap(AccessLog accessLog) throws Exception {
        if (accessLog.getAction().equals("SIM_SWAP")) {
            String sql = "SELECT COUNT(*) FROM access_logs WHERE subscriber_id = ? " +
                         "AND action = 'SIM_SWAP' AND accessed_at >= NOW() - INTERVAL '30 days'";
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, accessLog.getSubscriberId());
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 1) {
                Incident incident = new Incident();
                incident.setStaffId(accessLog.getStaffId());
                incident.setSessionId(accessLog.getSessionId());
                incident.setIncidentType("SIM_SWAP_FRAUD");
                incident.setSeverity("CRITICAL");
                incident.setDescription("Subscriber ID " + accessLog.getSubscriberId() +
                    " has had multiple SIM swaps within 30 days. " +
                    "Possible social engineering attack.");
                incident.setStatus("OPEN");
                incidentDAO.createIncident(incident);
            }
        }
    }
}