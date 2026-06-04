package dao;

import model.AccessLog;
import java.util.List;

public interface AccessLogDAO {
    
    void logAccess(AccessLog accessLog) throws Exception;
    List<AccessLog> getAllLogs() throws Exception;
    List<AccessLog> getLogsByStaffId(int staffId) throws Exception;
    List<AccessLog> getLogsBySessionId(int sessionId) throws Exception;
    int countAccessByStaffInLastMinutes(int staffId, int minutes) throws Exception;
}