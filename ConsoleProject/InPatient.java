package HospitalManagementSystem;
import java.time.*;
public class InPatient extends Patient{
    String patientId;
    Room room;
    LocalDate admitDate;
    static int num = 101+(HospitalManagementSystem.r.allInPatients.size());
    InPatient(String name,int age,String contact,String address,char gender,String bloodGroup,String disease,Doctor inchargeDoctor,Room room){
        super(name, age, contact, address, gender, bloodGroup,disease,inchargeDoctor);
        patientId = "IP"+num++;
        this.room = room;
        admitDate = LocalDate.now();
    }
    public String displayInPatient(){
        return displayPatient()+"\nPatient ID : "+patientId+"\nRoom No : "+room.roomNo+"\nAdmitted Date : "+admitDate;
    }  
    public void updateDiseas(String disease){
        this.disease = disease;
    }
    public String getID(){
        return patientId;
    }
    public String getDoctor(){
        return "Doctor Name    : "+inchargeDoctor.name+"\n"+
               "Specialization : "+inchargeDoctor.special;
    }
    public String getRoom(){
        return "Room No   : "+room.roomNo+"\n"+
               "Room Type : "+room.roomType;
    }
}