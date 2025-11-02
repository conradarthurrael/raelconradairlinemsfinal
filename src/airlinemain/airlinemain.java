package airlinemain;
import config.config;
import java.util.Scanner;

public class airlinemain {
    public static void main(String[] args) {
        config db = new config();
        user useroptions = new user();
        manager manageroptions = new manager();
        db.connectDB();
        String conditionmain, condition2;
        do{
        Scanner scan = new Scanner(System.in);
        int option, option2, option3;
        int password=1234;
        System.out.println("------------------------------");
        System.out.println("AIRLINE MANAGEMENT SYSTEM");
        System.out.println("------------------------------");
        System.out.println("1. User");
        System.out.println("2. Manager");
        System.out.println("3. Exit");
        System.out.println("Enter Option: ");
        option=scan.nextInt();
        switch(option){
            case 1:
                useroptions.useroption();
                break;
            case 2:
            System.out.println("Enter Password: ");
            password=scan.nextInt();
            while(password!=1234){
            System.out.println("Invalid password, please reenter Password: ");
            password=scan.nextInt();
            }
              manageroptions.manageroptions();
              break;
            case 3:
                System.out.println("Exiting, thank you for using the program. ");
                break;
        }
        System.out.println("Do you want to make another action?: ");
        conditionmain=scan.next();
        }
        while(conditionmain.equalsIgnoreCase("yes"));
        }
    }
