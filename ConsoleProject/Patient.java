package HospitalManagementSystem;
public class Patient extends Person{
    String disease;
    Doctor inchargeDoctor;
    Patient(String name,int age,String contact,String address,char gender,String bloodGroup,String disease,Doctor inchargeDoctor){
        super(name, age, contact, address, gender, bloodGroup);
        this.disease = disease;
        this.inchargeDoctor = inchargeDoctor;
    }
    public String displayPatient(){
        return displayInfo()+"\nDisease : "+disease+"\nIncharge Doctor : "+inchargeDoctor.name;
    }
}