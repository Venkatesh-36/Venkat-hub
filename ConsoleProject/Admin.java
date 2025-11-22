package HospitalManagementSystem;
import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Scanner;
public class Admin extends Staff{
    String email;
    String certificateNumber;
    Receptionist receptionist;
    File file2;
    File f4;
    String adminId = "A001";
    ArrayList <Doctor> allDoctors = new ArrayList<>();
    Admin(String name,int age,String contact,String address,char gender,String bloodGroup,double salary,String email,String certificateNumber){
        super(name, age, contact, address, gender, bloodGroup, salary);
        this.email = email;
        this.certificateNumber = certificateNumber;
    }
    public String displayAdmin(){
        return displayStaff()+"\nAdmin ID : "+adminId+"Admin Email : "+email+"\nAdmin Certificate Number : "+certificateNumber;
    }
    public void createallDoctorFile(){
        file2 = new File("Hospital Data");
        file2.mkdir();
        f4 = new File(file2,"allDoctor.txt");
        try{
            f4.createNewFile();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void addDoctor(Doctor d){
        try{
            FileWriter fw = new FileWriter(f4,true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(d.doctorId+","+d.name+","+d.age+","+d.contact+","+d.address+","+d.gender+","+d.bloodGroup+","+d.salary+","+d.special+","+d.NoOfPatient+"\n");
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        allDoctors.add(d);
    }
    public void removeDoctor(String id){
        HospitalManagementSystem hms = new HospitalManagementSystem();
        Scanner input = new Scanner(System.in);
        boolean found = false;
        for(int i=0;i<allDoctors.size();i++){
            if((allDoctors.get(i).doctorId).equals(id) ){
                if((allDoctors.get(i).Inpatients.size()) == 0){
                    allDoctors.remove(i);
                    found = true;
                    System.out.println("The Doctor is removed.");
                    break;
                }
                else{
                    for(int j=0;j<allDoctors.get(i).Inpatients.size();j++){
                        InPatient Ip = allDoctors.get(i).Inpatients.get(j);
                            isDoctor:
                            while(true){
                                System.out.println("Available Doctors :");
                                for(int k=0;k<allDoctors.size();k++){
                                    if(!(allDoctors.get(k).doctorId).equals(allDoctors.get(i).doctorId)){
                                        System.out.println(allDoctors.get(i).doctorId+" - "+allDoctors.get(i).name+"("+allDoctors.get(i).special+")");
                                    }
                                }
                                System.out.print("Enter the doctor ID : ");
                                String did = input.nextLine();
                                for(int k=0;k<allDoctors.size();k++){
                                    if(((allDoctors.get(k).doctorId).equals(did))&&(!(allDoctors.get(k)).equals(allDoctors.get(i)))){
                                        found = true;
                                        Doctor d = allDoctors.get(k);
                                        allDoctors.get(i).Inpatients.get(j).inchargeDoctor = d;
                                        System.out.println("The Doctor is changed.");
                                        break isDoctor;
                                    }
                                }
                                System.out.println("Enter the correct Doctor ID.");
                            }
                    }
                    allDoctors.remove(i);
                    found = true;
                    System.out.println("The Doctor is removed.");
                    break;
                }
            }
        }
        for(int i=0;i<hms.passwords.size();i++){
            if((hms.passwords.get(i).id).equals(id)){
                hms.passwords.remove(i);
            }
        }
        hms.updatepassword();
        if(found == false){
            System.out.println("The Doctor is not founded.");
        }
        try{
            FileWriter fw = new FileWriter(f4);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i=0;i<allDoctors.size();i++){
                Doctor d = allDoctors.get(i);
                bw.write(d.doctorId+","+d.name+","+d.age+","+d.contact+","+d.address+","+d.gender+","+d.bloodGroup+","+d.salary+","+d.special+","+d.NoOfPatient+"\n");
            }
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        updateDoctor();
        receptionist.updateIn();
    }
    public void displayallDoctors(){
        try{
            FileReader fr = new FileReader(f4);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                System.out.println(
                    "Staff ID           : "+arr[0]+"\n"+
                    "Name               : "+arr[1]+"\n"+
                    "Age                : "+arr[2]+"\n"+
                    "Contact            : "+arr[3]+"\n"+
                    "Address            : "+arr[4]+"\n"+
                    "Gender             : "+arr[5]+"\n"+
                    "BloodGroup         : "+arr[6]+"\n"+
                    "Salary             : "+arr[7]+"\n"+
                    "Specialization     : "+arr[8]+"\n"+
                    "Number of Patients : "+arr[9]
                );
                line = br.readLine();
                System.out.println("            -----*****-----");
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void addArrayDoctor(){
        try{
            FileReader fr = new FileReader(f4);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                Doctor d = new Doctor(arr[1],Integer.parseInt(arr[2]),arr[3],arr[4],arr[5].charAt(0),arr[6],Double.parseDouble(arr[7]),arr[8]);
                d.doctorId = arr[0];
                allDoctors.add(d);
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void updateDoctor(){
        try{
            FileWriter fw = new FileWriter(f4);
            BufferedWriter bw = new BufferedWriter(fw);
            for(int i=0;i<allDoctors.size();i++){
                Doctor d = allDoctors.get(i);
                bw.write(d.doctorId+","+d.name+","+d.age+","+d.contact+","+d.address+","+d.gender+","+d.bloodGroup+","+d.salary+","+d.special+","+d.NoOfPatient+"\n");
            }
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}