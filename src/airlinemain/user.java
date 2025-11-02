package airlinemain;
import config.config;
import java.util.Scanner;
public class user {
    
    public void viewusers2(){
        config db = new config();
                    String votersQuery = "SELECT * FROM usertable";
                    String[] votersHeaders = {"userid", "username"};
                    String[] votersColumns = {"user_id", "user_name"};
                    db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    
    public void viewof() {
        config db = new config();
        String votersQuery = "SELECT * FROM ongoingflights INNER JOIN usertable ON usertable.user_id = ongoingflights.user_id INNER JOIN flighttable ON flighttable.flight_id = ongoingflights.flight_id INNER JOIN airplanetable ON airplanetable.airplane_id = flighttable.airplane_id";
        String[] votersHeaders = {"Flight No.", "User Namee", "Flight ID", "Flight Name", "Airplane Name"};
        String[] votersColumns = {"flight_no", "user_name", "flight_id", "flight_name", "airplane_name"};
        
        db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    public void viewflights() {
        config db = new config();
        String votersQuery = "SELECT * FROM flighttable";
        String[] votersHeaders = {"Flight ID", "Flight Name", "Departure", "Time", "Date", "From", "To", "Airplane ID"};
        String[] votersColumns = {"flight_id", "flight_name", "departure", "flight_time", "flight_date", "flight_from", "flight_to", "airplane_id"};
        
        db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
   public void useroption(){
       config db = new config();
       Scanner scan = new Scanner(System.in);
       user useroptions = new user();
       int options, userage, option2, flightid, userid, option3, fntu, useridfntu, flightidfntu, fntc;
       String username, email, password, address, type, loginemail, loginpassword;
       boolean bool11 = true;
       while(bool11){
        System.out.println("--------------------");
        System.out.println("USER");
        System.out.println("--------------------");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("Enter Option: ");
        options = scan.nextInt();
        switch(options){
            case 1:
                System.out.println("Enter username: ");
                username=scan.next();
                System.out.println("Enter email: ");
                email=scan.next();
                while(true){
                String userselection = "SELECT * FROM usertable WHERE user_email=?";
                    java.util.List<java.util.Map<String, Object>> result3 = db.fetchRecords(userselection, email);
                    if(result3.isEmpty()){
                        break;
                    }
                    else{
                        System.out.println("Email already exists, enter new email: ");
                        email=scan.next();
                    }
                }
                System.out.println("Enter password: ");
                password=scan.next();
                String hashedpass = db.hashPassword(password);
                System.out.println("Enter address: ");
                address=scan.next();
                System.out.println("Enter age: ");
                userage=scan.nextInt();
                System.out.println("What type of user are you?: ");
                type=scan.next();
                String adduser = "INSERT INTO usertable(user_name, user_email, user_password, user_address, user_age, user_type, user_status) VALUES(?, ?, ?, ?, ?, ?, ?)";
                db.addRecord(adduser, username, email, hashedpass, address, userage, type, "PENDING");
                break;
            case 2:
                System.out.println("Enter Email: ");
                loginemail=scan.next();
                System.out.println("Enter Password: ");
                loginpassword=scan.next();
                String hashedpass2 = db.hashPassword(loginpassword);
                    String qry = "SELECT * FROM usertable WHERE user_email=? AND user_password=?";
                    java.util.List<java.util.Map<String,Object>> result = db.fetchRecords(qry, loginemail, hashedpass2), result3 = db.fetchRecords(qry,loginemail, hashedpass2);
                    if(result.isEmpty()){
                        System.out.println("Invalid Credentials!");
                        break;
                    }
                    java.util.Map<String, Object> user = result3.get(0);
                    String stat = user.get("user_status").toString();
                    if(stat.equals("PENDING")||stat.equals("DISABLED")){
                        System.out.println("Your account is still pending or is being disabled");
                    }
                    else{
                boolean bool2 = true;
                while(bool2){
                System.out.println("Login success!");
                System.out.println("--------------------");
                System.out.println("CHOOSE AN OPTION");
                System.out.println("--------------------");
                System.out.println("1. View Flights");
                System.out.println("2. Book a Flight");
                System.out.println("3. Manage my Flights");
                System.out.println("4. Exit");
                System.out.println("--------------------");
                System.out.println("Enter Option: ");
                option2=scan.nextInt();
                switch(option2){
                    case 1:
                        System.out.println("--------------------");
                        System.out.println("View Flights");
                        System.out.println("--------------------");
                        useroptions.viewflights();
                        break;
                    case 2:
                        System.out.println("--------------------");
                        System.out.println("Book a Flight");
                        System.out.println("--------------------");
                        useroptions.viewusers2();
                        System.out.println("Enter your user ID: ");
                        userid=scan.nextInt();
                        System.out.println("Enter Flight ID: ");
                        flightid=scan.nextInt();
                        String ofsql = "INSERT INTO ongoingflights(user_id, flight_id) VALUES(?, ?)";
                        db.addRecord(ofsql, userid, flightid);
                        break;
                    case 3:
                        boolean bool3 = true;
                        while(bool3){
                        System.out.println("--------------------");
                        System.out.println("Manage my Flights");
                        System.out.println("--------------------");
                            System.out.println("1. View My Flights");
                            System.out.println("2. Update My Flights");
                            System.out.println("3. Cancel My Flights");
                            System.out.println("4. Exit");
                            System.out.println("---------------------");
                            System.out.println("Enter Option: ");
                            option3=scan.nextInt();
                            switch(option3){
                                case 1:
                                    System.out.println("--------------------");
                                    System.out.println("View My Flights");
                                    System.out.println("--------------------");
                                    useroptions.viewof();
                                    break;
                                case 2:
                                    System.out.println("--------------------");
                                    System.out.println("Update My Flights");
                                    System.out.println("--------------------");
                                    System.out.println("Enter flight no. to update: ");
                                    fntu=scan.nextInt();
                                    System.out.println("Enter your user ID to confirm: ");
                                    useridfntu=scan.nextInt();
                                    System.out.println("Enter Flight ID to update: ");
                                    flightidfntu=scan.nextInt();
                                    String fntuupdate = "UPDATE ongoingflights SET user_id = ?, flight_id = ? WHERE flight_no = ?";
                                    db.updateRecord(fntuupdate, useridfntu, flightidfntu, fntu);
                                    break;
                                case 3:
                                    System.out.println("--------------------");
                                    System.out.println("Cancel My Flights");
                                    System.out.println("--------------------");
                                    System.out.println("Enter Flight no. to cancel: ");
                                    fntc = scan.nextInt();
                                    String deletefntc = "DELETE FROM ongoingflights WHERE flight_no = ?";
                                    db.deleteRecord(deletefntc, fntc);
                                    break;
                            }
                            if(option3==4)
                                break;
                        }
                        break;
                        
                }
                if(option2==4)
                    break;
            }
                break;
          }
                    break;
        }
        if(options==3)
            break;
    }
   }
}
