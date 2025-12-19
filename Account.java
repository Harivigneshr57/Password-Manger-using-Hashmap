package HashMap;

public class Account {
    String username;
    String password;

    Account(String username,String password){
        this.username = username;
        this.password = password;
    }

    String getUsername(){
        return username;
    }

    String getPassword(){
        return password;
    }

    public  String toString(){
        return      "UserName : "+getUsername()+
                  "\nPassWord : "+getPassword();
    }

}

