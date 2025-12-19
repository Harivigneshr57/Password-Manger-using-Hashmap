package HashMap;

public class User {
    String name;
    String pass;
    UniqueMap<String,Account> savedAccounts = new UniqueMap<>();

    User(String name,String pass){
        this.name = name;
        this.pass = pass;
    }

    void addAccount(String site,Account acc){
        savedAccounts.push(site,acc);
    }

    void removeAccount(String site){
        savedAccounts.delete(site);
    }

    Account getAccount(String site){
        return savedAccounts.getValue(site);
    }

    UniqueMap<String,Account> listAccounts(){
        return savedAccounts;
    }

    public String toString(){
        return     "Master Name     : "+name+
                 "\nMaster PassWord : "+pass;
    }



}

