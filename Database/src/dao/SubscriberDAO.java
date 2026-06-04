package dao;

import model.Subscriber;
import java.util.List;

public interface SubscriberDAO {
    
    void addSubscriber(Subscriber subscriber) throws Exception;
    Subscriber getSubscriberById(int id) throws Exception;
    Subscriber getSubscriberByPhone(String phoneNumber) throws Exception;
    List<Subscriber> getAllSubscribers() throws Exception;
    void updateSubscriber(Subscriber subscriber) throws Exception;
    void deleteSubscriber(int id) throws Exception;
    List<Subscriber> getHighValueSubscribers() throws Exception;
    boolean isGhostSubscriber(String phoneNumber, String idNumber) throws Exception;
}