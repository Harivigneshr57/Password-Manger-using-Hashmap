package HashMap;

import java.sql.*;

public class Connections {
    Connection con = null;
    PreparedStatement pst = null;

    public Connections(){
        try{
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Users","root","Hari,annam02");
        }
        catch(Exception e){
            e.fillInStackTrace();
        }
    }

    public void insertUsers(String username, String pass) throws SQLException {
        try {
            String query = "INSERT INTO users(username, password) VALUES (?, ?)";
            pst = con.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, pass);
            pst.executeUpdate();
            System.out.println("Sign In Successful!");
        }
        catch (Exception e) {
            e.fillInStackTrace();
        }
    }

    public boolean checkUser(String username) throws SQLException {
        try {
            String query = "SELECT * FROM users WHERE username = ?";
            pst = con.prepareStatement(query);
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();
            return rs.next();
        }
        catch (Exception e) {
            e.fillInStackTrace();
        }
        return false;
    }

    public int getUserId(String username) throws SQLException {
        try {
            String query = "SELECT userid FROM users WHERE username = ?";
            pst = con.prepareStatement(query);
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt("userid");
            }
        }
        catch (Exception e) {
            e.fillInStackTrace();
        }
        return -1;
    }

    public void insertAccount(String username, String pass,String site,int userid) throws SQLException {
        try {
            String query = "INSERT INTO account(userid,username, password,site) VALUES (?, ?,?,?)";
            pst = con.prepareStatement(query);
            pst.setInt(1,userid);
            pst.setString(2, username);
            pst.setString(3, pass);
            pst.setString(4,site);
            pst.executeUpdate();
            System.out.println("Account added successfully!!");
        }
        catch (Exception e) {
            System.out.println(e);
            e.fillInStackTrace();
        }
    }

    public void deleteAccount(String site,int userId) throws SQLException {
        String sql = "DELETE FROM account WHERE site = ? AND userid = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, site);
        pst.setInt(2, userId);
        int rows = pst.executeUpdate();
        System.out.println("Account deleted successfully");
    }

    public boolean signin(String userName,String password){
        try {
            String query = "SELECT * FROM users WHERE username = ? AND password = ?";
            pst = con.prepareStatement(query);
            pst.setString(1,userName);
            pst.setString(2,password);
            ResultSet rs = pst.executeQuery();
            if(rs.next()){
                return true;
            }
        } catch (SQLException e) {
            e.fillInStackTrace();
        }
        return false;
    }

    public void loadData(UniqueMap<String,Account> savedAccounts,int userid){
        try {
            String query = "SELECT * FROM account WHERE userid = ?";
            pst = con.prepareStatement(query);
            pst.setInt(1, userid);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                savedAccounts.push(rs.getString("site"), new Account(rs.getString("username"), rs.getString("password")));
            }
        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }


}
