package service;

import model.User;

public class TransactionService {

    public void sendMoney(User sender, User receiver, int amount, int enteredPin) {

        if(sender.pin != enteredPin) {
            System.out.println("❌ Wrong PIN");
            return;
        }

        if(sender.balance >= amount) {
            sender.balance -= amount;
            receiver.balance += amount;

            String msg1 = "Sent " + amount + " to " + receiver.upiId;
            String msg2 = "Received " + amount + " from " + sender.upiId;

            sender.history.add(msg1);
            receiver.history.add(msg2);

            System.out.println("✅ Transaction Successful");
        } else {
            System.out.println("❌ Insufficient Balance");
        }
    }
}