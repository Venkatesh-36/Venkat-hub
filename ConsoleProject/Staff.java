package HospitalManagementSystem;
public class Staff extends Person{
    double salary;
    Staff(String name,int age,String contact,String address,char gender,String bloodGroup,double salary){
        super(name, age, contact, address, gender, bloodGroup);
        this.salary = salary;
    }
    public String displayStaff(){
        return displayInfo()+"\nSalary : "+salary;
    }
}