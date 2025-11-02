package airlinemain;
import config.config;
import java.util.Scanner;
public class manager {
    
    public void viewof2() {
        config db = new config();
        String votersQuery = "SELECT * FROM ongoingflights INNER JOIN usertable ON usertable.user_id = ongoingflights.user_id INNER JOIN flighttable ON flighttable.flight_id = ongoingflights.flight_id INNER JOIN airplanetable ON airplanetable.airplane_id = flighttable.airplane_id";
        String[] votersHeaders = {"Flight No.", "User Namee", "Flight ID", "Flight Name", "Airplane Name"};
        String[] votersColumns = {"flight_no", "user_name", "flight_id", "flight_name", "airplane_name"};
        
        db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    
    public void viewusers(){
        config db = new config();
                    String votersQuery = "SELECT * FROM usertable";
                    String[] votersHeaders = {"userid", "useremail", "username", "useraddress", "userage", "usertype", "userstatus"};
                    String[] votersColumns = {"user_id", "user_email", "user_name", "user_address", "user_age", "user_type", "user_status"};
                    db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    
    public void viewflights() {
        config db = new config();
        String votersQuery = "SELECT * FROM flighttable";
        String[] votersHeaders = {"Flight ID", "Flight Name", "Departure", "Time", "Date", "From", "To", "Airplane ID"};
        String[] votersColumns = {"flight_id", "flight_name", "departure", "flight_time", "flight_date", "flight_from", "flight_to", "airplane_id"};
        
        db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    
    public void viewvehicles(){
        config db = new config();
                    String votersQuery = "SELECT * FROM airplanetable";
                    String[] votersHeaders = {"airplaneid", "airplanename", "capacity"};
                    String[] votersColumns = {"airplane_id", "airplane_name", "capacity"};
                    db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }

    public void manageroptions(){
        config db = new config();
        Scanner scan = new Scanner(System.in);
        manager manage = new manager();
        int option4, option5, capacity, airplaneidupdate, airplaneiddelete, option6, flightairplaneid, flightidupdate, flightairplaneidupdate, flightiddelete;
        int option7;
        String airplanename, flightname, flightdeparture, flighttime, flightdate, flightfrom, flightto;
        String flightnameupdate, flightdepartureupdate, flighttimeupdate, flightdateupdate, flightfromupdate, flighttoupdate;
        boolean bool9 = true;
        while(bool9){
        System.out.println("--------------------");
        System.out.println("MANAGER");
        System.out.println("--------------------");
        System.out.println("1. Planes");
        System.out.println("2. Flights");
        System.out.println("3. Users");
        System.out.println("4. Track Users");
        System.out.println("5. Exit");
        System.out.println("--------------------");
        System.out.println("Enter Options: ");
        option4=scan.nextInt();
        switch(option4){
            case 1:
                boolean bool4 = true;
                while(bool4){
                System.out.println("--------------------");
                System.out.println("PLANES");
                System.out.println("--------------------");
                System.out.println("1. Add an Airplane");
                System.out.println("2. View an Airplane");
                System.out.println("3. Update an Airplane");
                System.out.println("4. Delete an Airplane");
                System.out.println("5. Exit");
                System.out.println("--------------------");
                System.out.println("Enter Option: ");
                option5=scan.nextInt();
                boolean bool6 = true;
                while(bool6){
                switch(option5){
                    case 1:
                        System.out.println("--------------------");
                        System.out.println("Add an Airplane");
                        System.out.println("--------------------");
                        System.out.println("Enter Airplane Name: ");
                        airplanename=scan.next();
                        System.out.println("Enter Airplane Capacity: ");
                        capacity=scan.nextInt();
                    
                    String airplanesql = "INSERT INTO airplanetable(airplane_name, capacity) VALUES(?, ?)";
                    db.addRecord(airplanesql, airplanename, capacity);
                        break;
                    case 2:
                        System.out.println("--------------------");
                        System.out.println("View an Airplane");
                        System.out.println("--------------------");
                        manage.viewvehicles();
                        break;
                    case 3:
                        manage.viewvehicles();
                    System.out.println("Enter Airplane ID to update: ");
                    airplaneidupdate=scan.nextInt();
                    System.out.println("Enter Airplane Name: ");
                    airplanename=scan.next();
                    System.out.println("Enter Airplane Capacity: ");
                    capacity=scan.nextInt();
                    String airplanesqlupdate = "UPDATE airplanetable SET airplane_name = ?, capacity = ? WHERE airplane_id = ?";
                    db.updateRecord(airplanesqlupdate, airplanename, capacity, airplaneidupdate);
                    break;
                    case 4:
                        manage.viewvehicles();
                    System.out.println("Enter Airplane ID to delete: ");
                    airplaneiddelete=scan.nextInt();
                    String airplanesqldelete = "DELETE FROM airplanetable WHERE airplane_id = ?";
                    db.deleteRecord(airplanesqldelete, airplaneiddelete);
                    break;
                }
                break;
                }
                if(option5==5)
                        break;
                }
                break;
            case 2:
                boolean bool7 = true;
                while(bool7){
                System.out.println("--------------------");
                System.out.println("FLIGHTS");
                System.out.println("--------------------");
                System.out.println("1. Create a flight");
                System.out.println("2. View a flight");
                System.out.println("3. Update a flight");
                System.out.println("4. Delete a flight");
                System.out.println("5. Exit");
                System.out.println("--------------------");
                System.out.println("Enter Option: ");
                option6=scan.nextInt();
                switch(option6){
                    case 1:
                        System.out.println("-------------------");
                        System.out.println("Create a flight");
                        System.out.println("-------------------");
                        System.out.println("Enter flight name: ");
                    flightname=scan.next();
                    System.out.println("Enter flight departure: ");
                    flightdeparture=scan.next();
                    System.out.println("Enter flight time: ");
                    flighttime=scan.next();
                    System.out.println("Enter flight date: ");
                    flightdate=scan.next();
                    System.out.println("Where is the flight coming from?: ");
                    flightfrom=scan.next();
                    System.out.println("Where is the flight headed?: ");
                    flightto=scan.next();
                    System.out.println("Enter airplane ID: ");
                    flightairplaneid=scan.nextInt();
                    
                    String flightsql = "INSERT INTO flighttable(flight_name, departure, flight_time, flight_date, flight_from, flight_to, airplane_id) VALUES(?, ?, ?, ?, ?, ?, ?)";
                    db.addRecord(flightsql, flightname, flightdeparture, flighttime, flightdate, flightfrom, flightto, flightairplaneid);
                    break;
                    case 2:
                        System.out.println("--------------------");
                        System.out.println("View a flight");
                        System.out.println("--------------------");
                        manage.viewflights();
                        break;
                    case 3:
                        System.out.println("--------------------");
                        System.out.println("Update a flight");
                        System.out.println("--------------------");
                        manage.viewflights();
                    System.out.println("Enter Flight ID to update: ");
                    flightidupdate=scan.nextInt();
                    System.out.println("Enter flight name: ");
                    flightnameupdate=scan.next();
                    System.out.println("Enter flight departure: ");
                    flightdepartureupdate=scan.next();
                    System.out.println("Enter flight time: ");
                    flighttimeupdate=scan.next();
                    System.out.println("Enter flight date: ");
                    flightdateupdate=scan.next();
                    System.out.println("Where is the flight coming from?: ");
                    flightfromupdate=scan.next();
                    System.out.println("Where is the flight headed?: ");
                    flighttoupdate=scan.next();
                    System.out.println("Enter airplane ID: ");
                    flightairplaneidupdate=scan.nextInt();
        String flightsqlUpdate = "UPDATE flighttable SET flight_name = ?, departure = ?, flight_time = ?, flight_date = ?, flight_from = ?, flight_to = ?, airplane_id = ? WHERE flight_id = ?";
        db.updateRecord(flightsqlUpdate, flightnameupdate, flightdepartureupdate, flighttimeupdate, flightdateupdate, flightfromupdate, flighttoupdate, flightairplaneidupdate, flightidupdate);
                   break;
                    case 4:
                        System.out.println("--------------------");
                        System.out.println("Delete a flight");
                        System.out.println("--------------------");
                        manage.viewflights();
                        System.out.println("Enter flight ID to delete");
                        flightiddelete=scan.nextInt();
                        String fisqlDelete = "DELETE FROM flighttable WHERE flight_id = ?";
                        db.deleteRecord(fisqlDelete, flightiddelete);
                        break;
                }
                if(option6==5)
                    break;
        }
                break;
            case 3:
                boolean bool8 = true;
                while(bool8){
                System.out.println("--------------------");
                System.out.println("USERS");
                System.out.println("--------------------");
                System.out.println("1. Add User");
                System.out.println("2. Approve a User");
                System.out.println("3. Disable a User");
                System.out.println("4. View Users");
                System.out.println("5. Update a User");
                    System.out.println("6. Exit");
                System.out.println("--------------------");
                System.out.println("Enter Option: ");
                option7=scan.nextInt();
                switch(option7){
                    case 1:
                        System.out.println("--------------------");
                        System.out.println("Add User");
                        System.out.println("--------------------");
                        System.out.println("Enter username: ");
                String username=scan.next();
                System.out.println("Enter email: ");
                String email=scan.next();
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
                String password=scan.next();
                String hashedpass = db.hashPassword(password);
                System.out.println("Enter address: ");
                String address=scan.next();
                System.out.println("Enter age: ");
                int userage=scan.nextInt();
                System.out.println("What type of user are you?: ");
                String type=scan.next();
                String adduser = "INSERT INTO usertable(user_name, user_email, user_password, user_address, user_age, user_type, user_status) VALUES(?, ?, ?, ?, ?, ?, ?)";
                db.addRecord(adduser, username, email, hashedpass, address, userage, type, "PENDING");
                break;
                    case 2:
                        System.out.println("--------------------");
                        System.out.println("Approve a user");
                        System.out.println("--------------------");
                        manage.viewusers();
                        System.out.println("Enter ID to approve: ");
                        int idtoapprove=scan.nextInt();
                        String idapproval = "UPDATE usertable SET user_status=? WHERE user_id=?";
                        db.updateRecord(idapproval, "APPROVED", idtoapprove);
                        break;
                    case 3:
                        System.out.println("--------------------");
                        System.out.println("Disable a user");
                        System.out.println("--------------------");
                        manage.viewusers();
                        System.out.println("Enter ID to approve: ");
                        int idtodisable=scan.nextInt();
                        String iddisable = "UPDATE usertable SET user_status=? WHERE user_id=?";
                        db.updateRecord(iddisable, "DISABLED", idtodisable);
                        break;
                    case 4:
                        manage.viewusers();
                        break;
                    case 5:
                        manage.viewusers();
                    System.out.println("Enter user ID to update: ");
                    int useridupdate=scan.nextInt();
                    System.out.println("Enter name: ");
                    String username2=scan.next();
                    System.out.println("Enter email: ");
                    String emailtoupdate=scan.next();
                    while(true){
                    String userselection2 = "SELECT * FROM usertable WHERE user_email=?";
                    java.util.List<java.util.Map<String, Object>> result4 = db.fetchRecords(userselection2, emailtoupdate);
                    if(result4.isEmpty()){
                        break;
                    }
                    else{
                        System.out.println("Email already exists, enter new email: ");
                        emailtoupdate=scan.next();
                    }
                }
                    System.out.println("Enter password: ");
                    String passwordtoupdate=scan.next();
                    String hashedpass2 = db.hashPassword(passwordtoupdate);
                    System.out.println("Enter address: ");
                    String useraddress=scan.next();
                    System.out.println("Enter age: ");
                    int userage2=scan.nextInt();
                    System.out.println("What type of user are you?: ");
                    String usertype=scan.next();
                    String useridsqlupdate = "UPDATE usertable SET user_name = ?, user_email = ?, user_password = ?, user_address = ?, user_age = ?, user_type = ? WHERE user_id = ?";
                    db.updateRecord(useridsqlupdate, username2, emailtoupdate, hashedpass2, useraddress, userage2, usertype, useridupdate);
                        break;
                }
                if(option7==6)
                    break;
                }
            case 4:
                manage.viewof2();
                break;
        }
        if(option4==5)
            break;
    }
    }
}
