package HashMap;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;


public class PasswordManager {
    Scanner scan = new Scanner(System.in);
    Connections c = new Connections();

    public static void main(String[] args) throws SQLException {
        PasswordManager m = new PasswordManager();
        System.out.println("PassWord Manager");
        outer:
        while (true) {
            System.out.println("1.Sign In");
            System.out.println("2.Sign Up");
            System.out.println("3.Exit");
            int choice = m.intCheck("Enter Your Choice : ");
            switch (choice) {
                case 1: {
                    m.signIn(m);
                    break;
                }
                case 2: {
                    m.signUp(m);
                    break;
                }
                case 3: {
                    break outer;
                }
                default: {
                    System.out.println("Enter Valid Option(1-3)");
                }
            }
        }
    }

    int intCheck(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                int choice = scan.nextInt();
                scan.nextLine();
                return choice;
            } catch (InputMismatchException e) {
                System.out.println("Enter Number as Input!!");
                scan.nextLine();
            }
        }
    }

    void signIn(PasswordManager m) throws SQLException {
        System.out.print("Enter User Name : ");
        String userName = scan.nextLine();
        System.out.print("Enter Password  : ");
        String password = scan.nextLine();
        boolean check = c.signin(userName,password);
        if(check){
            User u = new User(userName,password);
            int userid = c.getUserId(userName);
            c.loadData(u.savedAccounts,userid);
            userMenu(m,userName,u);
            System.out.println("Sigin Successfull!!");
        }
        else{
            System.out.println("No Account available for this username and password!!");
        }
    }

    void signUp(PasswordManager m) throws SQLException {
        String userName = "";
        User u =null;
        while (true) {
            System.out.print("Enter User Name : ");
            userName = scan.nextLine();
            boolean check = c.checkUser(userName);
            if (check) {
                System.out.println("UserName Already Exits!!");
            } else {
                System.out.print("Enter Password  : ");
                String password = scan.nextLine();
                c.insertUsers(userName, password);
                u = new User(userName,password);
                break;
            }
        }
        userMenu(m, userName,u);
    }

    void userMenu(PasswordManager m, String userName,User u) throws SQLException {
        inner : while (true) {
            System.out.println("\n===== PASSWORD MANAGER =====");
            System.out.println("1. Add Account");
            System.out.println("2. View Account");
            System.out.println("3. Delete Account");
            System.out.println("4. View All Accounts");
            System.out.println("5. Exit");
            int choice = m.intCheck("Enter Your Choice : ");
            switch (choice) {
                case 1: {
                    addAccount(u,userName);
                    break;
                }
                case 2:{
                    viewAccount(u);
                    break;
                }
                case 3: {
                    removeAccount(u,userName);
                    break;
                }
                case 4:{
                    allAccount(u);
                    break;
                }
                case 5:{
                    break inner;
                }
                default:{
                    System.out.println("Enter valid option!!");
                }
            }
        }

    }

    void addAccount(User u,String user) throws SQLException {
        System.out.print("Enter Site Name : ");
        String site = scan.nextLine();
        System.out.print("Enter Username or Email : ");
        String userName = scan.nextLine();
        System.out.print("Enter Password : ");
        String pass = scan.nextLine();
        int userId = c.getUserId(user);
        c.insertAccount(userName,pass,site,userId);
        Account a = new Account(userName,pass);
        u.savedAccounts.push(site,a);
    }

    void removeAccount(User u,String user) throws SQLException {
        System.out.print("Enter Site Name to remove : ");
        String site = scan.nextLine();
        boolean check =  u.savedAccounts.containsKey(site);
        if(check){
            int userId = c.getUserId(user);
            if (userId == -1) {
                System.out.println("User not found");
            }
            else {
                u.savedAccounts.delete(site);
                c.deleteAccount(site,userId);
            }
        }
        else {
            System.out.println("There is no Account in this Site!!");
        }
    }

    void viewAccount(User u){
        System.out.print("Enter the site name to show Account : ");
        String site = scan.nextLine();
        boolean check = u.savedAccounts.containsKey(site);
        if(check){
            System.out.println(u.savedAccounts.getValue(site));
        }
        else {
            System.out.println("No Accounts available in this site!!");
        }
    }

    void allAccount(User u){
        Iterator user = u.savedAccounts.entrySet().iterator();
        if(!user.hasNext()){
            System.out.println("No Accounts added in this site!!");
        }
        else{
            while (user.hasNext()){
                System.out.println(user.next());
            }
        }
    }

}
