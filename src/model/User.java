package model;

import java.util.ArrayList;

public class User {
    public String name;
    public String upiId;
    public int balance;
    public int pin;
    public ArrayList<String> history;

    public User(String name, String upiId, int balance, int pin) {
        this.name = name;
        this.upiId = upiId;
        this.balance = balance;
        this.pin = pin;
        this.history = new ArrayList<>();
    }

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("UPI: " + upiId);
        System.out.println("Balance: " + balance);
    }

    public void showHistory() {
        if(history.isEmpty()) {
            System.out.println("No Transactions Yet");
        } else {
            for(String h : history) {
                System.out.println(h);
            }
        }
    }
}