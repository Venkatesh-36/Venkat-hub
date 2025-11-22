package HospitalManagementSystem;
public class Users {
    String id;
    String password;
    Users(String id,String password){
        this.id = id;
        this.password = password;
    }
    public String passworddisplay(){
        return "User ID       : "+id+"\n"+
               "User Password : "+password;
    }
}