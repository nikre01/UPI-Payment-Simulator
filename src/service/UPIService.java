package service;

import model.User;
import java.util.HashMap;

public class UPIService {

    public HashMap<String, User> users = new HashMap<>();

    public void addUser(User user) {
        users.put(user.upiId, user);
    }

    public User getUser(String upiId) {
        return users.get(upiId);
    }

    public void showAllUsers() {
        for(User u : users.values()) {
            u.showDetails();
            System.out.println("-----------");
        }
    }
}