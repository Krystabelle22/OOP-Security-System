package dao;

import model.Staff;
import java.util.List;

public interface StaffDAO {
    
    void addStaff(Staff staff) throws Exception;
    Staff getStaffById(int id) throws Exception;
    Staff getStaffByEmployeeId(String employeeId) throws Exception;
    List<Staff> getAllStaff() throws Exception;
    void updateStaff(Staff staff) throws Exception;
    void deleteStaff(int id) throws Exception;
    void updateStatus(int id, String status) throws Exception;
    void incrementFailedAttempts(int id) throws Exception;
    void resetFailedAttempts(int id) throws Exception;
    int getFailedAttempts(int id) throws Exception;
}