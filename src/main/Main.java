package main;

import model.User;
import service.TransactionService;
import service.UPIService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UPIService upiService = new UPIService();
        TransactionService ts = new TransactionService();

        // Default Users
        User u1 = new User("Nikita", "nikita@upi", 5000, 1234);
        User u2 = new User("Rahul", "rahul@upi", 3000, 1111);

        upiService.addUser(u1);
        upiService.addUser(u2);

        while(true) {

            System.out.println("\n==== UPI MENU ====");
            System.out.println("1. Send Money");
            System.out.println("2. Check Balance");
            System.out.println("3. Transaction History");
            System.out.println("4. Show All Users");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Enter Your UPI: ");
                    String senderUpi = sc.next();

                    System.out.print("Enter Receiver UPI: ");
                    String receiverUpi = sc.next();

                    User sender = upiService.getUser(senderUpi);
                    User receiver = upiService.getUser(receiverUpi);

                    if(sender == null || receiver == null) {
                        System.out.println("❌ Invalid UPI ID");
                        break;
                    }

                    System.out.print("Enter Amount: ");
                    int amount = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    int pin = sc.nextInt();

                    ts.sendMoney(sender, receiver, amount, pin);
                    break;

                case 2:
                    System.out.print("Enter UPI: ");
                    String upi = sc.next();

                    User user = upiService.getUser(upi);
                    if(user != null) {
                        System.out.println("Balance: " + user.balance);
                    } else {
                        System.out.println("User Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter UPI: ");
                    String upiH = sc.next();

                    User userH = upiService.getUser(upiH);
                    if(userH != null) {
                        userH.showHistory();
                    } else {
                        System.out.println("User Not Found");
                    }
                    break;

                case 4:
                    upiService.showAllUsers();
                    break;

                case 5:
                    System.out.println("Thank You 🙏");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}