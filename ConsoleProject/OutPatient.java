package HospitalManagementSystem;
public class OutPatient extends Patient{
    String patientId;
    String purpose;
    boolean appointment;
    static int num = 101+(HospitalManagementSystem.r.allOutPatients.size());
    OutPatient(String name,int age,String contact,String address,char gender,String bloodGroup,String disease,Doctor inchargeDoctor,String purpose){
        super(name, age, contact, address, gender, bloodGroup,disease,inchargeDoctor);
        this.purpose = purpose;
        appointment = false;
        patientId = "OP"+num++;
    }
    public String displayOutPatient(){
        return displayPatient()+"\nPatient ID : "+patientId+"\nPurpose : "+purpose;
    }
    public void updateDiseas(String disease){
        this.disease = disease;
    }
    public void bookAppointment(){
        if(appointment == true){
            System.out.println("You are already booked the Appointment.");
        }
        else{
            appointment = true;
            System.out.println("Booking successful");
        }
    }
    public void cancelAppointment(){
        if(appointment == true){
            appointment = false;
            System.out.println("Your appointment is cancelled.");
        }
        else{
            System.out.println("You are not booked.");
        }
    }
    public String getID(){
        return patientId;
    }
    public String getDoctor(){
        return "Doctor Name    : "+inchargeDoctor.name+"\n"+
               "Specialization : "+inchargeDoctor.special;
    }
}