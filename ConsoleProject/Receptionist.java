package HospitalManagementSystem;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Scanner;
public class Receptionist extends Staff{
    ArrayList <InPatient> allInPatients = new ArrayList<>();
    ArrayList <OutPatient> allOutPatients = new ArrayList<>();
    ArrayList <Bill> allBills = new ArrayList<>();
    Admin admin;
    File file1;
    File f1;
    File f2;
    File f5;
    String receiptId = "R001";
    Receptionist(String name,int age,String contact,String address,char gender,String bloodGroup,double salary,Admin admin){
        super(name, age, contact, address, gender, bloodGroup, salary);
        this.admin = admin;
        admin.receptionist=this;
    }
    public String displayReceptionist(){
        return displayStaff()+"\nReceiptionist ID : "+receiptId+"\nReport To : "+admin.name;
    }
    public void displayallInPatient(){
        try{
            FileReader fr = new FileReader(f1);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                System.out.println(
                "Patient ID     : "+arr[0]+"\n"+
                "Name           : "+arr[1]+"\n"+
                "Age            : "+arr[2]+"\n"+
                "Contact        : "+arr[3]+"\n"+
                "Address        : "+arr[4]+"\n"+
                "Gender         : "+arr[5]+"\n"+
                "BloodGroup     : "+arr[6]+"\n"+
                "Disease        : "+arr[7]+"\n"+
                "Doctor Name    : "+arr[8]+"\n"+
                "Room No        : "+arr[9]+"\n"+
                "Admitted Date  : "+arr[10]);
                System.out.println("-----*****-----");
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void displayallOutPatient(){
        try{
            FileReader fr = new FileReader(f2);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                System.out.println(
                "Patient ID     : "+arr[0]+"\n"+
                "Name           : "+arr[1]+"\n"+
                "Age            : "+arr[2]+"\n"+
                "Contact        : "+arr[3]+"\n"+
                "Address        : "+arr[4]+"\n"+
                "Gender         : "+arr[5]+"\n"+
                "BloodGroup     : "+arr[6]+"\n"+
                "Disease        : "+arr[7]+"\n"+
                "Doctor Name    : "+arr[8]+"\n"+
                "Purpose        : "+arr[9]);
                System.out.println("-----*****-----");
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void createallFiles(){
        file1 = new File("Hospital Data");
        file1.mkdir();
        f1 = new File(file1,"allInPatient.txt");
        f2 = new File(file1,"allOutPatient.txt");
        f5 = new File(file1,"allBills.txt");
        try{
            f1.createNewFile();
            f2.createNewFile();
            f5.createNewFile();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void addInPatient(InPatient Ip){
        try{
            FileWriter fw = new FileWriter(f1,true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(Ip.patientId+","+Ip.name+","+Ip.age+","+Ip.contact+","+Ip.address+","+Ip.gender+","+Ip.bloodGroup+","+Ip.disease+","+Ip.inchargeDoctor.name+","+Ip.room.roomNo+","+Ip.admitDate+"\n");
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        allInPatients.add(Ip);
        admin.updateDoctor();
    }
    public void dischargeInpatient(String id){
        boolean found = false;
        for(int i=0;i<allInPatients.size();i++){
            if((allInPatients.get(i).getID()).equals(id) ){
                allInPatients.get(i).room.setUnavailable();
                allInPatients.get(i).inchargeDoctor.removeInPatient(allInPatients.get(i));
                allInPatients.remove(i);
                System.out.println("The Patient is discharged.");
                found = true;
                break;
            }
        }
        if(found == false){
            System.out.println("The Patient is not founded.");
        }
        updateIn();
        admin.updateDoctor();
    }
    public void addOutPatient(OutPatient Op){
        try{
            FileWriter fw = new FileWriter(f2,true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(Op.patientId+","+Op.name+","+Op.age+","+Op.contact+","+Op.address+","+Op.gender+","+Op.bloodGroup+","+Op.disease+","+Op.inchargeDoctor.name+","+Op.purpose+"\n");
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        allOutPatients.add(Op);
        admin.updateDoctor();
    }
    public void updateInpatientDisease(String id,String disease){
        for(int i=0;i<allInPatients.size();i++){
            if((allInPatients.get(i).patientId).equals(id)){
                allInPatients.get(i).updateDiseas(disease);
                for(InPatient p : allInPatients.get(i).inchargeDoctor.Inpatients){
                    if(p.patientId == id){
                        p.updateDiseas(disease);
                        System.out.println("The Disease is Updated in In Patient.");
                        break;
                    }
                }
                break;
            }
        }
        updateIn();
    }
    public void updateOutpatientDisease(String id,String disease){
        boolean found = false;
        for(int i=0;i<allOutPatients.size();i++){
            if((allOutPatients.get(i).patientId).equals(id)){
                allOutPatients.get(i).updateDiseas(disease);
                for(OutPatient p : allOutPatients.get(i).inchargeDoctor.Outpatients){
                    if(p.patientId.equals(id)){
                        p.updateDiseas(disease);
                        System.out.println("The Disease is Updated in Out Patient.");
                        found = true;
                        break;
                    }
                }
                break;
            }
        }
        if(found == false){
            System.out.println("The Patient is not founded.");
        }
        updateOut();
    }
    public void bookPatientAppointment(String id){
        boolean found = false;
        for(int i=0;i<allOutPatients.size();i++){
            if((allOutPatients.get(i).patientId).equals(id)){
                allOutPatients.get(i).bookAppointment();
                for(OutPatient p : allOutPatients.get(i).inchargeDoctor.Outpatients){
                    if(p.patientId.equals(id)){
                        p.bookAppointment();
                        found = true;
                        break;
                    }
                }
                break;
            }
        }
        if(found == false){
            System.out.println("The Patient is not founded.");
        }
        updateOut();
    }
    public void cancelPatientAppointment(String id){
        boolean found = false;
        for(int i=0;i<allOutPatients.size();i++){
            if((allOutPatients.get(i).patientId).equals(id)){
                allOutPatients.get(i).cancelAppointment();
                for(OutPatient p : allOutPatients.get(i).inchargeDoctor.Outpatients){
                    if(p.patientId.equals(id)){
                        p.cancelAppointment();
                        found = true;
                        break;
                    }
                }
                break;
            }
        }
        if(found == false){
            System.out.println("The Patient is not founed.");
        }
        updateOut();
    }
    public void updateIn(){
        try{
            FileWriter fw = new FileWriter(f1);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i=0;i<allInPatients.size();i++){
                bw.write(allInPatients.get(i).patientId+","+allInPatients.get(i).name+","+allInPatients.get(i).age+","+allInPatients.get(i).contact+","+allInPatients.get(i).address+","+allInPatients.get(i).gender+","+allInPatients.get(i).bloodGroup+","+allInPatients.get(i).disease+","+allInPatients.get(i).inchargeDoctor.name+","+allInPatients.get(i).room.roomNo+","+allInPatients.get(i).admitDate+"\n");
            }
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void updateOut(){
        try{
            FileWriter fw = new FileWriter(f2);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i=0;i<allOutPatients.size();i++){
                bw.write(allOutPatients.get(i).patientId+","+allOutPatients.get(i).name+","+allOutPatients.get(i).age+","+allOutPatients.get(i).contact+","+allOutPatients.get(i).address+","+allOutPatients.get(i).gender+","+allOutPatients.get(i).bloodGroup+","+allOutPatients.get(i).disease+","+allOutPatients.get(i).inchargeDoctor.name+","+allOutPatients.get(i).purpose+"\n");
            }
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void transferRoom(String id,Room r){
        boolean found = false;
        for(int i=0;i<allInPatients.size();i++){
            if(((allInPatients.get(i).patientId).equals(id))){
                allInPatients.get(i).room.setUnavailable();
                allInPatients.get(i).room = r;
                found = true;
                System.out.println("The Patient is room chaged.");
                break;
            }
        }
        if(found == false){
            System.out.println("The Id is not founded.");
        }
        updateIn();
        HospitalManagementSystem.h1.updateRoom();
    }
    public void updateArrayInPatient(){
        int num = 0;
        HospitalManagementSystem hms = new HospitalManagementSystem();
        try{
            FileReader fr = new FileReader(f1);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                Doctor d=null;
                Room r = null;
                for(int i=0;i<admin.allDoctors.size();i++){
                   if((admin.allDoctors.get(i).name).equals(arr[8])){
                        d = admin.allDoctors.get(i);
                        num = i;
                   }
                }
                for(int i=0;i<HospitalManagementSystem.h1.rooms.size();i++){
                    int num1 = Integer.parseInt(arr[9]);
                    if((HospitalManagementSystem.h1.rooms.get(i).roomNo) == num1){
                        r = HospitalManagementSystem.h1.rooms.get(i);
                        HospitalManagementSystem.h1.rooms.get(i).isAvailable = true;
                    }
                }
                InPatient Ip = new InPatient(arr[1],(Integer.parseInt(arr[2])),arr[3],arr[4],arr[5].charAt(0),arr[6],arr[7],d,r);
                Ip.patientId = arr[0];
                allInPatients.add(Ip);
                admin.allDoctors.get(num).addDoctorInPatient(Ip);
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        HospitalManagementSystem.h1.updateRoom();
    }
    public void updateArrayOutPatient(){
        try{
            FileReader fr = new FileReader(f2);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                Doctor d =null;
                int num =0;
                for(int i=0;i<admin.allDoctors.size();i++){
                   if((admin.allDoctors.get(i).name).equals(arr[8])){
                        d = admin.allDoctors.get(i);
                        num = i;
                   }
                }
                OutPatient Op = new OutPatient(arr[1],Integer.parseInt(arr[2]),arr[3],arr[4],arr[5].charAt(0),arr[6],arr[7],d,arr[9]);
                Op.patientId = arr[0];
                allOutPatients.add(Op);
                admin.allDoctors.get(num).addDoctorOutPatient(Op);
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void displayAllBills(){
        for(int i=0;i<allBills.size();i++){
            System.out.println(allBills.get(i).displayBill());
            System.out.println("---------*****---------");
        }
    }
    public double calculateRevenue(){
        double total =0;
        for(int i=0;i<allBills.size();i++){
            total += allBills.get(i).total;
        }
        return total;
    }
    public void generateBill(){
        Scanner input = new Scanner(System.in);
        String id;
        double tcost = 0;
        double mcost = 0;
        double acharge = 0;
        isID:
        while(true){
            System.out.print("Enter the Patient ID : ");
            id = input.nextLine();
            for(int i=0;i<allInPatients.size();i++){
                if((allInPatients.get(i).patientId).equals(id)){
                    break isID;
                }
            }
            for(int i=0;i<allOutPatients.size();i++){
                if((allOutPatients.get(i).patientId).equals(id)){
                    break isID;
                }
            }
            System.out.println("ID is not founded.");
        }
        while(true){
            System.out.print("Enter the Treatment Cost : ");
            try{
                tcost = input.nextDouble();
            }
            catch(InputMismatchException e){
                System.out.println(e.getMessage());
            }
            if(tcost >= 0){
                break;
            }
            else{
                System.out.println("Enter the valid data.");
            }
        }
         while(true){
            System.out.print("Enter the Medicine Cost : ");
            try{
                mcost = input.nextDouble();
            }
            catch(InputMismatchException e){
                System.out.println(e.getMessage());
            }
            if(mcost >= 0){
                break;
            }
            else{
                System.out.println("Enter the valid data.");
            }
        }
         while(true){
            System.out.print("Enter the Additional Charge : ");
            try{
                acharge = input.nextDouble();
            }
            catch(InputMismatchException e){
                System.out.println(e.getMessage());
            }
            if(acharge >= 0){
                break;
            }
            else{
                System.out.println("Enter the valid data.");
            }
        }
        boolean found = false;
        for(int i=0;i<allBills.size();i++){
            if(!(allBills.get(i).patientId).equals(id)){
                Bill b = new Bill(id,tcost,mcost,acharge);
                found = true;
                allBills.add(b);
                addBill(b);
                System.out.println("Your bill is sent pls check your profile.");
                break;
            }
        }
        if(!found){
            System.out.println("Your bill is already give pls check it.");
        }
    }
    public void addBill(Bill b){
        try{
            FileWriter fw = new FileWriter(f5,true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(b.patientId+","+b.treatmentCost+","+","+b.medicineCost+","+b.additionalCharge+","+b.total+"\n");
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void updateArrayBill(){
        try{
            FileReader fr = new FileReader(f5);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                Bill b = new Bill(arr[0],Double.parseDouble(arr[1]),Double.parseDouble(arr[2]),Double.parseDouble(arr[3]));
                allBills.add(b);
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void updatebill(){
        try{
            FileWriter fw = new FileWriter(f5);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i=0;i<allBills.size();i++){
                bw.write(allBills.get(i).patientId+","+allBills.get(i).treatmentCost+","+allBills.get(i).medicineCost+","+allBills.get(i).additionalCharge+","+allBills.get(i).total+"\n");
            }
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}