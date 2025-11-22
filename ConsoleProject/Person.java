package HospitalManagementSystem;
public class Person{
    String name;
    int age;
    String contact;
    String address;
    char gender;
    String bloodGroup;
    Person(String name,int age,String contact,String address,char gender,String bloodGroup){
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.address = address;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
    }
    public String displayInfo(){
        return "Name : "+name+"\nAge : "+age+"\nGender : "+gender+"\nBloodGroup : "+bloodGroup+"\nContact : "+contact+"\nAddress : "+address;
    }
}