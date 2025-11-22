package HospitalManagementSystem;
import java.util.ArrayList;
public class Doctor extends Staff{
    ArrayList <InPatient> Inpatients = new ArrayList<>();
    ArrayList <OutPatient> Outpatients = new ArrayList<>();
    String doctorId;
    String special;
    int NoOfPatient;
    int appointmentNo;
    static int num = 101+(HospitalManagementSystem.a.allDoctors.size());
    Doctor(String name,int age,String contact,String address,char gender,String bloodGroup,double salary,String special){
        super(name, age, contact, address, gender, bloodGroup, salary);
        this.special = special;
        NoOfPatient = (Inpatients.size()+Outpatients.size());
        doctorId = "D"+num++;
        appointmentNo = 0;
    }
    public String displayDoctor(){
        return displayStaff()+"\nDoctor ID : "+doctorId+"\nSpecial : "+special+"\nNumber of Patients : "+NoOfPatient;
    }
    public void displayDoctorInPatient(){
        for(int i=0;i<Inpatients.size();i++){
            System.out.println(Inpatients.get(i).displayInPatient());
            System.out.println("-----*****-----");
        }
    }
    public String getId(){
        return doctorId;
    }
    public void displayDoctorOutPatient(){
        for(int i=0;i<Outpatients.size();i++){
            System.out.println(Outpatients.get(i).displayOutPatient());
            System.out.println("-----*****-----");
        }
    }
    public void addDoctorInPatient(InPatient Ip){
        Inpatients.add(Ip);
        NoOfPatient = (Inpatients.size()+Outpatients.size());
    }
    public void addDoctorOutPatient(OutPatient Op){
        Outpatients.add(Op);
        NoOfPatient = (Inpatients.size()+Outpatients.size());
    }
    public String getTotalPatient(){
        return "Total Patients     : "+Inpatients.size()+"\n"+
               "Total Appointments : "+Outpatients.size();
    }
    public void removeInPatient(InPatient Ip){
        Inpatients.remove(Ip);
        NoOfPatient = (Inpatients.size()+Outpatients.size());
    }
    public void removeOutPatient(OutPatient Op){
        Outpatients.remove(Op);
        NoOfPatient = (Inpatients.size()+Outpatients.size());
    }
}