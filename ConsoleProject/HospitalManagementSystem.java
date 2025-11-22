package HospitalManagementSystem;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
public class HospitalManagementSystem {
    ArrayList <Users> passwords = new ArrayList<>();
    static Receptionist r;
    static Admin a;
    static Hospital h1;
    File files;
    File f3;
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        HospitalManagementSystem hms = new HospitalManagementSystem();
        a = new Admin("Arun",12,"9876543210","1/2,North Street",'M',"o+ve",100000.00,"arun1@gmail.com","MBBS27654");
        r = new Receptionist("Kavitha",12,"4312567890","1/2 East Street",'F',"B+ve",10000.00,a);
        h1 = new Hospital("Healing Heaven Hospital","1/2 South Street","400-345-00001",5,a);
        a.createallDoctorFile();
        r.createallFiles();
        hms.passwordFiles();
        h1.createRoomFile();
        a.addArrayDoctor();
        h1.updateArrayRoom();
        r.updateArrayInPatient();
        r.updateArrayOutPatient();
        r.updateArrayBill();
        hms.addArrayPassword();
        a.updateDoctor();
        System.out.println("===WELCOME===");
        System.out.println("Welcome to the "+h1.name);
        String role;
        int choice = 0;
        isRole:
        while(true){
            choice = 0;
            System.out.println("You can enter the following types of IDs:");
            System.out.println("- Doctor ID (e.g., D101)");
            System.out.println("- Admin ID (e.g., A001)");
            System.out.println("- Reception ID (e.g., R001)");
            System.out.println("- Inpatient ID (e.g., IP101)");
            System.out.println("- Outpatient ID (e.g., OP101)");
            System.out.print("Enter your ID : ");
            role = input.nextLine();
            if(role.length() == 0){
                System.out.println("Enter the Valid input.");
                continue;
            }
            if(role.equals("A001")){
                for(int i=0;i<hms.passwords.size();i++){
                    if((hms.passwords.get(i).id).equals(role)){
                        int count = 0;
                        do{
                            System.out.print("Enter your Password : ");
                            String pass = input.nextLine();
                            if((hms.passwords.get(i).password).equals(pass)){
                                choice = 1;
                                break;
                            }
                            count++;
                            System.out.println("Wrong password.");
                        }while(count < 3);
                    }
                }
            }
            if(role.equals("R001")){
                for(int i=0;i<hms.passwords.size();i++){
                    if((hms.passwords.get(i).id).equals(role)){
                        int count = 0;
                        do{
                            System.out.print("Enter your Password : ");
                            String pass = input.nextLine();
                            if((hms.passwords.get(i).password).equals(pass)){
                                choice = 2;
                                break;
                            }
                            count++;
                            System.out.println("Wrong password.");
                        }while(count < 3);
                    }
                }
            }
            for(int i=0;i<a.allDoctors.size();i++){
                if(role.equals(a.allDoctors.get(i).doctorId)){
                    for(int j=0;j<hms.passwords.size();j++){
                        if((hms.passwords.get(j).id).equals(role)){
                            int count = 0;
                            do{
                                System.out.print("Enter your Password : ");
                                String pass = input.nextLine();
                                if((hms.passwords.get(j).password).equals(pass)){
                                    choice = 3;
                                    break;
                                }
                                count++;
                                System.out.println("Wrong password.");
                            }while(count < 3);
                        }
                    }
                    break;
                }
            }
            for(int i=0;i<r.allInPatients.size();i++){
                if(role.equals(r.allInPatients.get(i).patientId)){
                    for(int j=0;j<hms.passwords.size();j++){
                        if((hms.passwords.get(j).id).equals(role)){
                            int count = 0;
                            do{
                                System.out.print("Enter your Password : ");
                                String pass = input.nextLine();
                                if((hms.passwords.get(j).password).equals(pass)){
                                    choice = 4;
                                    break;
                                }
                                count++;
                                System.out.println("Wrong password.");
                            }while(count < 3);
                        }
                    }
                    break;
                }
            }
            for(int i=0;i<r.allOutPatients.size();i++){
                if(role.equals(r.allOutPatients.get(i).patientId)){
                    for(int j=0;j<hms.passwords.size();j++){
                        if((hms.passwords.get(j).id).equals(role)){
                            int count = 0;
                            do{
                                System.out.print("Enter your Password : ");
                                String pass = input.nextLine();
                                if((hms.passwords.get(j).password).equals(pass)){
                                    choice = 5;
                                    break;
                                }
                                count++;
                                System.out.println("Wrong password.");
                            }while(count < 3);
                        }
                    }
                    break;
                }
            }
            if(choice == 0){
                System.out.println("Your are the wrong person so Your Access id denied..");
                break;
            }
                if(choice == 1){
                    while(true){
                        int adminInput =0;
                        System.out.print("-----*****-----\nMenu :\n1.Display All Doctors.\n2.OverView of the Hospital.\n3.Add Doctor.\n4.Remove Doctor.\n5.Display Receptionist Details.\n6.Hospital Profile.\n7.Back.\n8.Exit\n-----*****-----\nEnter what you want : ");
                        try{
                            adminInput = input.nextInt();
                        }
                        catch(InputMismatchException e){
                            System.out.println("Invalid data");
                            input.next();
                            adminInput = 0;
                            continue;
                        }
                        if(adminInput == 1){
                            System.out.println("-----*****-----");
                            a.displayallDoctors();
                            System.out.println("-----*****-----");
                        }
                        else if(adminInput == 2){
                            System.out.println("-----*****-----");
                            System.out.println("=========================");
                            System.out.println("Welcome to the "+h1.name);
                            System.out.println("=========================");
                            System.out.println("===== HOSPITAL DETAILS =====");
                            System.out.println(h1.displayHospital()+"\n");
                            System.out.println("===== RECEPTIONIST DETAILS =====");
                            System.out.println(r.displayReceptionist()+"\n");
                            System.out.println("===== DOCTORS DETAILS =====");
                            a.displayallDoctors();
                            System.out.println("===== ALL IN PATIENTS DETAILS =====");
                            r.displayallInPatient();
                            System.out.println("===== ALL OUT PATIENTS DETAILS =====");
                            r.displayallOutPatient();
                            System.out.println("\n=======================");
                            System.out.println("-----*****-----");
                        }
                        else if(adminInput == 3){
                            input.nextLine();
                            System.out.println("-----*****-----");
                            Doctor d = hms.inputDoctor();
                            a.addDoctor(d);
                            System.out.print("Create the password : ");
                            String pass = input.nextLine();
                            Users u = new Users(d.doctorId,pass);
                            hms.passwords.add(u);
                            hms.updatepassword();
                            System.out.println("The Doctor is Added successfully.");
                            System.out.println("-----*****-----");
                        }
                        else if(adminInput == 4){
                            input.nextLine();
                            System.out.println("-----*****-----");
                            System.out.print("Enter the Doctor Id : ");
                            String id = input.nextLine();
                            if(id.length() == 0){
                                System.out.println("No Data.");
                            }
                            boolean found = false;
                            for(int i=0;i<a.allDoctors.size();i++){
                                if((a.allDoctors.get(i).doctorId).equals(id)){
                                    found = true;
                                    a.removeDoctor(id);
                                    break;
                                }
                            }
                            if(found == false){
                                System.out.println("The ID is not founded.");
                            }
                            System.out.println("-----*****-----");
                        }
                        else if(adminInput == 5){
                            System.out.println("-----*****-----");
                            System.out.println(r.displayReceptionist()+"\n");
                            System.out.println("-----*****-----");
                        }
                        else if(adminInput == 6){
                            System.out.println("-----*****-----");
                            System.out.println(h1.displayHospital()+"\n");
                            System.out.println("-----*****-----");
                        }
                        else if(adminInput == 7){
                            System.out.println("Thank you for your visiting.");
                            System.out.println("-----*****------");
                            input.nextLine();
                            break;
                        }
                        else if(adminInput == 8){
                            System.out.println("Thank you for your visiting.");
                            break isRole;
                        }
                        else{
                            System.out.println("Wrong choice try again.");
                            System.out.println("-----*****-----");
                        }
                    }
                }
                else if(choice == 2){
                    while(true){
                        System.out.print("-----*****-----\nMenu :\n1.Display All Patients.\n2.Add Patient.\n3.Discharge Patient.\n4.Add Room.\n5.Display All Rooms.\n6.Remove the Room.\n7.Transfer Room.\n8.Update the Patient Disease.\n9.Change InPatient's Doctor.\n10.Generate Bill.\n11.Display All Bill.\n12.Display Total Revenue.\n13.Back\n14.Exit.\n-----*****-----\nEnter what you want : ");
                        int receptionistInput = 0;
                        try{
                            receptionistInput = input.nextInt();
                            input.nextLine();
                        }
                        catch(InputMismatchException e){
                            System.out.println("Invalid data");
                            input.next();
                            receptionistInput = 0;
                            continue;
                        }
                        if(receptionistInput == 1){
                            System.out.println("----- All InPatients -----");
                            r.displayallInPatient();
                            System.out.println("----- All OutPatients -----");
                            r.displayallOutPatient();
                        }
                        else if(receptionistInput == 2){
                            while(true){
                                System.out.print("-----*****-----\n1.InPatient.\n2.OutPatient.\n3.Back.\n-----*****-----\nEnter what you want : ");
                                int add = 0;
                                try{
                                    add = input.nextInt();
                                }
                                catch(InputMismatchException e){
                                    System.out.println("Invalid data");
                                    input.next();
                                    add = 0;
                                    continue;
                                }
                                if(add == 1){
                                    InPatient p = hms.inputInPatient();
                                    input.nextLine();
                                    r.addInPatient(p);
                                    System.out.print("Create the password : ");
                                    String pass = input.nextLine();
                                    Users u = new Users(p.patientId ,pass);
                                    hms.passwords.add(u);
                                    hms.updatepassword();
                                    h1.updateRoom();
                                    System.out.println("The Patient is added successfully.");
                                    System.out.println("-----*****-----");
                                }
                                else if(add == 2){
                                    OutPatient p = hms.inputOutPatient();
                                    input.nextLine();
                                    r.addOutPatient(p);
                                    System.out.print("Create the password : ");
                                    String pass = input.nextLine();
                                    Users u = new Users(p.patientId ,pass);
                                    hms.passwords.add(u);
                                    hms.updatepassword();
                                    System.out.println("The Patient is added Successfully.");
                                    System.out.print("-----*****-----");
                                }
                                else if(add == 3){
                                    break;
                                }
                                else{
                                    System.out.print("Wrong input try again.");
                                    System.out.println("-----*****-----");
                                }
                            }
                        }
                        else if(receptionistInput == 3){
                            System.out.print("Enter the Patient ID : ");
                            String pid = input.nextLine();
                            if(pid.length() == 0){
                                System.out.println("No data.");
                            }
                            r.dischargeInpatient(pid);
                            for(int i=0;i<hms.passwords.size();i++){
                                if((hms.passwords.get(i).id).equals(pid)){
                                    hms.passwords.remove(i);
                                }
                            }
                            hms.updatepassword();
                            h1.updateRoom();
                            System.out.println("-----*****-----");
                        }
                        else if(receptionistInput == 4){
                            System.out.print("Enter the Room type : ");
                            String type = input.nextLine();
                            Room r1 = new Room(type);
                            h1.addRoom(r1);
                            System.out.println("The Room is added.");
                            System.out.println("-----******-----");
                        }
                        else if(receptionistInput == 5){
                            h1.displayallRoom();
                        }
                        else if(receptionistInput == 6){
                            int num = 0;
                            while(true){
                                System.out.print("Enter the Room No : ");
                                try{
                                    num = input.nextInt();
                                    input.nextLine();
                                    break;
                                }
                                catch(InputMismatchException e){
                                    System.out.println("Invalid data");
                                    input.next();
                                    num = 0;
                                    continue;
                                }
                            }
                        for(int i=0;i<r.allInPatients.size();i++){
                            if((r.allInPatients.get(i).room.roomNo) == num){
                                isFound:
                                while(true){
                                    boolean found = false;
                                    for(int j=0;j<h1.rooms.size();j++){
                                        if(!(h1.rooms.get(j).isAvailable)){
                                            found = true;
                                            System.out.println("Available Rooms : ");
                                            System.out.println(h1.rooms.get(j).roomNo);
                                        }
                                    }
                                    if(found == false){
                                        System.out.println("No available Rooms here so you create the Room.");
                                        System.out.print("Enter the Room Type : ");
                                        String type = input.nextLine();
                                        Room r = new Room(type);
                                        h1.rooms.add(r);
                                        h1.updateRoom();
                                        continue;
                                    }
                                    System.out.print("Enter the Room No : ");
                                    int roomNo = 0;
                                    try{
                                        roomNo = input.nextInt();
                                    }          
                                    catch(InputMismatchException e){
                                        System.out.println(e.getMessage());
                                    }              
                                    input.nextLine();
                                    for(int j=0;j<h1.rooms.size();j++){
                                        if((h1.rooms.get(j).roomNo) == roomNo){
                                            Room room = h1.rooms.get(i);
                                            r.allInPatients.get(i).room = room;
                                            System.out.println("The Room is changed.");
                                            break isFound;
                                        }
                                    }
                                    System.out.println("Enter correct room no : ");
                                }
                            }
                        }
                        r.updateIn();
                        h1.removeRoom(num);
                        System.out.println("-----*****-----");
                        }
                        else if(receptionistInput == 7){
                            String pid ;
                            isComplete:
                            while(true){
                                System.out.println("Enter the Patient Id : ");
                                pid = input.nextLine();
                                for(int i=0;i<r.allInPatients.size();i++){
                                    if((r.allInPatients.get(i).patientId).equals(pid)){
                                        break isComplete;
                                    }
                                }
                            }
                            isFinish:
                            while(true){
                                boolean found = false;
                                System.out.println("Available Rooms : ");
                                for(int j=0;j<hms.h1.rooms.size();j++){
                                    if(!(hms.h1.rooms.get(j).isAvailable)){
                                        found = true;
                                        System.out.println(hms.h1.rooms.get(j).roomNo);
                                    }
                                }
                                if(found == false){
                                    System.out.println("No available Rooms here so you create the Room.");
                                    System.out.print("Enter the Room Type : ");
                                    String type = input.nextLine();
                                    Room r = new Room(type);
                                    hms.h1.rooms.add(r);
                                    hms.h1.updateRoom();
                                    continue;
                                }
                                System.out.print("Enter the Room No : ");
                                int roomNo = 0;
                                try{
                                    roomNo = input.nextInt();
                                }          
                                catch(InputMismatchException e){
                                    System.out.println(e.getMessage());
                                }
                                for(int j=0;j<hms.h1.rooms.size();j++){
                                    if((h1.rooms.get(j).roomNo) == roomNo){
                                        Room room = h1.rooms.get(j);
                                        r.transferRoom(pid,room);
                                        break isFinish;
                                    }
                                }
                                System.out.println("-----******------");
                            }
                            r.updateIn();
                        }
                        else if(receptionistInput == 8){
                            while(true){
                                System.out.print("-----*****-----\n1.InPatient.\n2.OutPatient.\n3.Back.\n-----*****-----\nEnter what you want : ");
                                int update = 0;
                                try{
                                    update = input.nextInt();
                                }
                                catch(InputMismatchException e){
                                    System.out.println("Invalid data");
                                    input.next();
                                    update = 0;
                                    continue;
                                }
                                input.nextLine();
                                String pid;
                                if(update == 1){
                                    isChecked:
                                    while(true){
                                        System.out.print("Enter the Patient ID : ");
                                        pid = input.nextLine();
                                        for(int i=0;i<r.allInPatients.size();i++){
                                            if((r.allInPatients.get(i).patientId).equals(pid)){
                                                break isChecked;
                                            }
                                        }
                                        System.out.println("The ID is not founded.");
                                    }
                                    String disease;
                                    while(true){
                                        System.out.print("Enter the Disease : ");
                                        disease = input.nextLine();
                                        if(disease.length() == 0){
                                            System.out.println("Enter valid data.");
                                            continue;
                                        }
                                        else{
                                            break;
                                        }
                                    }
                                    r.updateInpatientDisease(pid,disease);
                                    System.out.println("-----*****-----");
                                }
                                else if(update == 2){
                                    isChecked:
                                    while(true){
                                        System.out.print("Enter the Patient ID : ");
                                        pid = input.nextLine();
                                        if(pid.length() == 0){
                                            System.out.println("No data.");
                                            continue;
                                        }
                                        for(int i=0;i<r.allOutPatients.size();i++){
                                            if((r.allOutPatients.get(i).patientId).equals(pid)){
                                            break isChecked;
                                        }
                                    }
                                    System.out.println("The ID is not founded.");
                                    }
                                    String disease;
                                    while(true){
                                        System.out.print("Enter the Disease : ");
                                        disease = input.nextLine();
                                        if(disease.length() == 0){
                                            System.out.println("Enter valid data.");
                                            continue;
                                        }
                                        else{
                                            break;
                                        }
                                    }
                                    r.updateOutpatientDisease(pid,disease);
                                    System.out.print("-----*****-----");
                                }
                                else if(update == 3){
                                    break;
                                }
                                else{
                                    System.out.print("Wrong input try again.");
                                    System.out.println("-----*****-----");
                                }
                            }
                        }
                        else if(receptionistInput == 9){
                            System.out.print("Enter the Patient ID : ");
                            String pid = input.nextLine();
                            if(pid.length() == 0){
                                System.out.println("No Data");
                            }
                            boolean found = false;
                            isDoctor:
                            for(int i=0;i<r.allInPatients.size();i++){
                                if((r.allInPatients.get(i).patientId).equals(pid)){
                                    while(true){
                                        System.out.println("Available Doctors :");
                                        for(int j=0;j<a.allDoctors.size();j++){
                                            if(!(a.allDoctors.get(j).doctorId).equals(r.allInPatients.get(i).inchargeDoctor.doctorId)){
                                                System.out.println(a.allDoctors.get(j).doctorId+" - "+a.allDoctors.get(j).name+"("+a.allDoctors.get(j).special+")");
                                            }
                                        }
                                        System.out.print("Enter the doctor ID : ");
                                        String did = input.nextLine();
                                        for(int j=0;j<a.allDoctors.size();j++){
                                            if(((a.allDoctors.get(j).doctorId).equals(did))&&(!(a.allDoctors.get(j).doctorId).equals(r.allInPatients.get(i).inchargeDoctor.doctorId))){
                                                found = true;
                                                Doctor d = a.allDoctors.get(j);
                                                r.allInPatients.get(i).inchargeDoctor = d;
                                                System.out.println("The Doctor is changed.");
                                                break isDoctor;
                                            }
                                        }
                                        System.out.println("Enter the correct Doctor ID.");
                                    }
                                }
                            }
                            a.updateDoctor();
                            r.updateIn();
                            if(!found){
                                System.out.println("ID is not founded.");
                            }
                        }
                        else if(receptionistInput == 10){
                            System.out.println("-----*****-----");
                            r.generateBill();
                            System.out.println("-----*****-----");
                        }
                        else if(receptionistInput == 11){
                            System.out.println("-----*****-----");
                            r.displayAllBills();
                            System.out.println("-----*****-----");
                        }
                        else if(receptionistInput == 12){
                            System.out.println("----*****-----");
                            System.out.println("Total Revenue : "+r.calculateRevenue());
                            System.out.println("----*****-----");
                        }
                        else if(receptionistInput == 13){
                            input.nextLine();
                            break;
                        }
                        else if(receptionistInput == 14){
                            System.out.println("Thank you for your visiting.");
                            break isRole;
                        }
                        else{
                            System.out.println("Wrong input try again.");
                            System.out.println("-----*****-----");
                        }
                    
                    }
                }
                else if(choice == 3){
                    while(true){
                        System.out.print("-----*****-----\nMenu :\n1.Display My Inpatient.\n2.Display My OutPatient.\n3.Total Appointments.\n4.My Profile.\n5.Back.\n6.Exit\n-----*****-----\nEnter what you want : ");
                        int doctorInput = 0;
                        try{
                            doctorInput = input.nextInt();
                        }
                        catch(InputMismatchException e){
                            System.out.println("Invalid data");
                            input.next();
                            doctorInput = 0;
                            continue;
                        }
                        if(doctorInput == 1){
                            for(int i=0;i<a.allDoctors.size();i++){
                                if((a.allDoctors.get(i).doctorId).equals(role)){
                                    a.allDoctors.get(i).displayDoctorInPatient();
                                }
                            }
                        }
                        else if(doctorInput == 2){
                            for(int i=0;i<a.allDoctors.size();i++){
                                if((a.allDoctors.get(i).doctorId).equals(role)){
                                    a.allDoctors.get(i).displayDoctorOutPatient();
                                }
                            }
                        }
                        else if(doctorInput == 3){
                            for(int i=0;i<a.allDoctors.size();i++){
                                if((a.allDoctors.get(i).doctorId).equals(role)){
                                    System.out.println(a.allDoctors.get(i).getTotalPatient());
                                }
                            }
                        }
                        else if(doctorInput == 4){
                            for(int i=0;i<a.allDoctors.size();i++){
                                if((a.allDoctors.get(i).doctorId).equals(role)){
                                    System.out.println(a.allDoctors.get(i).displayDoctor());
                                }
                            }
                        }
                        else if(doctorInput == 5){
                            input.nextLine();
                            break;
                        }
                        else if(doctorInput == 6){
                            System.out.println("Thank you for your visiting.");
                            break isRole;
                        }
                        else{
                            System.out.println("Wrong input try again.");
                            System.out.println("-----*****-----");
                        }
                    }
                }
                else if(choice == 4){
                    while(true){
                        System.out.print("-----*****-----\nMenu :\n1.My Profile.\n2.My Doctor Info.\n3.My Room Details.\n4.Display Bill.\n5.Back.\n6.Exit\n-----*****-----\nEnter what you want : ");
                        int inPatient = 0;
                        try{
                            inPatient = input.nextInt();
                        }
                        catch(InputMismatchException e){
                            System.out.println("Invalid data");
                            input.next();
                            inPatient = 0;
                            continue;
                        }
                        if(inPatient == 1){
                            for(int i=0;i<r.allInPatients.size();i++){
                                if((r.allInPatients.get(i).patientId).equals(role)){
                                    System.out.println(r.allInPatients.get(i).displayInPatient());
                                }
                            }
                        }
                        else if(inPatient == 2){
                            System.out.println("-----*****-----");
                            for(int i=0;i<r.allInPatients.size();i++){
                                if((r.allInPatients.get(i).patientId).equals(role)){
                                    InPatient Ip = r.allInPatients.get(i);
                                    System.out.println(Ip.getDoctor());
                                }
                            }
                            System.out.println("-----*****-----");
                        }
                        else if(inPatient == 3){
                            System.out.println("-----*****-----");
                            for(int i=0;i<r.allInPatients.size();i++){
                                if((r.allInPatients.get(i).patientId).equals(role)){
                                    InPatient Ip = r.allInPatients.get(i);
                                    System.out.println(Ip.getRoom());
                                }
                            }
                            System.out.println("-----*****-----");
                        }
                        else if(inPatient == 4){
                            boolean found = false;
                            for(int i=0;i<r.allInPatients.size();i++){
                                if((r.allInPatients.get(i).patientId).equals(role)){
                                    for(int j=0;j<r.allBills.size();j++){
                                        Bill b = r.allBills.get(j);
                                        if((b.patientId).equals(role)){
                                            found = true;
                                            System.out.println("Patient Name : "+r.allInPatients.get(i).name);
                                            System.out.println(b.displayBill());
                                        }
                                    }
                                }
                            }
                            if(!found){
                                System.out.println("Your bill is not Updated pls meet the Reception.");
                            }
                        }
                        else if(inPatient == 5){
                            input.nextLine();
                            break;
                        }
                        else if(inPatient == 6){
                            System.out.println("Thank you for your visiting.");
                            break isRole;
                        }
                        else{
                            System.out.println("Wrong input try again.");
                            System.out.println("-----*****-----");
                        }
                    }
                }
                else if(choice == 5){
                    while(true){
                        System.out.print("-----******-----\nMenu :\n1.Book Appointment.\n2.Cancel Appoitment.\n3.My Profile.\n4.Check my Doctor info.\n5.Display Bill\n6.View Doctor.\n7.Update Disease.\n8.Back.\n9.Exit.\n-----******------\nEnter what you want : ");
                        int OutPatient = 0;
                        try{
                            OutPatient = input.nextInt();
                            input.nextLine();
                        }
                        catch(InputMismatchException e){
                            System.out.println("Invalid data");
                            input.next();
                            OutPatient = 0;
                            continue;
                        }
                        if(OutPatient == 1){
                            for(int i=0;i<r.allOutPatients.size();i++){
                                if((r.allOutPatients.get(i).patientId).equals(role)){
                                    r.allOutPatients.get(i).bookAppointment();
                                }
                            }
                            r.updateOut();
                        }
                        else if(OutPatient == 2){
                            for(int i=0;i<r.allOutPatients.size();i++){
                                if((r.allOutPatients.get(i).patientId).equals(role)){
                                    r.allOutPatients.get(i).cancelAppointment();
                                }
                            }
                            r.updateOut();
                        }
                        else if(OutPatient == 3){
                            for(int i=0;i<r.allOutPatients.size();i++){
                                if((r.allOutPatients.get(i).patientId).equals(role)){
                                    System.out.println(r.allOutPatients.get(i).displayOutPatient());
                                }
                            }
                        }
                        else if(OutPatient == 4){
                            for(int i=0;i<r.allOutPatients.size();i++){
                                if((r.allOutPatients.get(i).patientId).equals(role)){
                                    OutPatient Op = r.allOutPatients.get(i);
                                    System.out.println(Op.getDoctor());
                                }
                            }
                        }
                        else if(OutPatient == 5){
                            boolean found = false;
                            for(int i=0;i<r.allOutPatients.size();i++){
                                if((r.allOutPatients.get(i).patientId).equals(role)){
                                    for(int j=0;j<r.allBills.size();j++){
                                        Bill b = r.allBills.get(j);
                                        if((b.patientId).equals(role)){
                                            found = true;
                                            System.out.println("Patient Name : "+r.allOutPatients.get(i).name);
                                            System.out.println(b.displayBill());
                                        }
                                    }
                                }
                            }
                            if(!found){
                                System.out.println("Your bill is not Updated pls meet the Reception.");
                            }
                        }
                        else if(OutPatient == 6){
                            System.out.println("-----*****-----");
                            boolean found = false;
                            isDoctor:
                            for(int i=0;i<r.allOutPatients.size();i++){
                                if((r.allOutPatients.get(i).patientId).equals(role)){
                                    while(true){
                                        System.out.println("Available Doctors :");
                                        for(int j=0;j<a.allDoctors.size();j++){
                                            System.out.println(a.allDoctors.get(j).doctorId+" - "+a.allDoctors.get(j).name+"("+a.allDoctors.get(j).special+")");
                                        }
                                        System.out.print("Enter the doctor ID : ");
                                        String did = input.nextLine();
                                        for(int j=0;j<a.allDoctors.size();j++){
                                            if((a.allDoctors.get(j).doctorId).equals(did)){
                                                found = true;
                                                Doctor d = a.allDoctors.get(i);
                                                r.allOutPatients.get(i).inchargeDoctor = d;
                                                System.out.println("The Doctor is changed.");
                                                break isDoctor;
                                            }
                                        }
                                        System.out.println("Enter the correct Doctor ID.");
                                    }
                                }
                            }
                            a.updateDoctor();
                            r.updateOut();
                            if(!found){
                                System.out.println("ID is not founded.");
                            }
                            System.out.println("-----*****-----");
                        }
                        else if(OutPatient == 7){
                            System.out.println("-----*****-----");
                            String disease;
                            while(true){
                                System.out.print("Enter the Disease : ");
                                disease = input.nextLine();
                                if(disease.length() == 0){
                                    System.out.println("Enter valid data.");
                                    continue;
                                }
                                else{
                                    break;
                                }
                            }
                            r.updateOutpatientDisease(role,disease);
                            System.out.println("-----*****-----");
                        }
                        else if(OutPatient == 8){
                            input.nextLine();
                            break;
                        }
                        else if(OutPatient == 9){
                            System.out.println("Thank you for your visiting.");
                            break isRole;
                        }
                        else{
                            System.out.println("Wrong input try again.");
                            System.out.println("-----******-----");
                        }
                    }
                }
                else{
                System.out.println("Wrong choice try again.");
                System.out.println("-----*****-----");
                }   
        }
    }
    public void passwordFiles(){
        files = new File("Hospital Data");
        files.mkdir();
        f3 = new File(files,"password.txt");
        try{
            f3.createNewFile();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void updatepassword(){
        try{
            FileWriter fw = new FileWriter(f3);
            BufferedWriter bw = new BufferedWriter(fw);
            for(int i=0;i<passwords.size();i++){
                Users u = passwords.get(i);
                bw.write(u.id+","+u.password+"\n");
            }
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void addArrayPassword(){
        try{
            FileReader fr = new FileReader(f3);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                Users u = new Users(arr[0],arr[1]);
                passwords.add(u);
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public Doctor inputDoctor(){
        Scanner input = new Scanner(System.in);
        HospitalManagementSystem hms = new HospitalManagementSystem();
        System.out.print("Enter the Name : ");
        String name = input.nextLine();
        int age = 0;
        while(true){
            System.out.print("Enter the Age : ");
            try{
                age = input.nextInt();
                break;
            }
            catch(InputMismatchException e){
                System.out.println("Invalid data");
                input.nextLine();
                continue;
            }
        }
        input.nextLine();
        System.out.print("Enter the Contact : ");
        String contact = input.nextLine();
        System.out.print("Enter the address : ");
        String address = input.nextLine();
        char gender;
        while(true){
            System.out.print("Enter the Gender(M/F) : ");
            String gen = input.nextLine().toUpperCase();
            if((gen.length() == 1)&&((gen.equals("M")) || (gen.equals("F")))){
                gender = gen.charAt(0);
                break;
            }
            else{
                System.out.println("Invalid data.");
                continue;
            }
        }
        System.out.print("Enter the Blood Group : ");
        String blood = input.nextLine();
        double salary = 0;
        while(true){
            System.out.print("Enter the Salary : ");
            try{
                salary = input.nextDouble();
                break;
            }
            catch(InputMismatchException e){
                System.out.println("Invalid data.");
                input.nextLine();
                continue;
            }
        }
        input.nextLine();
        System.out.print("Enter your Speacilaization : ");
        String special = input.nextLine();
        Doctor d = new Doctor(name,age,contact,address,gender,blood,salary,special);
        return d;
    }
    public InPatient inputInPatient(){
        Scanner input = new Scanner(System.in);
        HospitalManagementSystem hms = new HospitalManagementSystem();
        System.out.print("Enter the Name : ");
        String name = input.nextLine();
        int age = 0;
        while(true){
            System.out.print("Enter the Age : ");
            try{
                age = input.nextInt();
                break;
            }
            catch(InputMismatchException e){
                System.out.println("Invalid data");
                input.nextLine();
                continue;
            }
        }
        input.nextLine();
        System.out.print("Enter the Contact : ");
        String contact = input.nextLine();
        System.out.print("Enter the address : ");
        String address = input.nextLine();
        char gender;
        while(true){
            System.out.print("Enter the Gender(M/F) : ");
            String gen = input.nextLine().toUpperCase();
            if((gen.length() == 1)&&((gen.equals("M")) || (gen.equals("F")))){
                gender = gen.charAt(0);
                break;
            }
            else{
                System.out.println("Invalid data.");
                continue;
            }
        }
        System.out.print("Enter the Blood Group : ");
        String blood = input.nextLine();
        System.out.print("Enter the Disease : ");
        String disease = input.nextLine();
        while(true){
            System.out.println("Available Doctors :");
            for(int i=0;i<a.allDoctors.size();i++){
                System.out.println(a.allDoctors.get(i).doctorId+" - "+a.allDoctors.get(i).name+"("+a.allDoctors.get(i).special+")");
            }
            System.out.print("Enter the doctor ID : ");
            String did = input.nextLine();
            for(int i=0;i<a.allDoctors.size();i++){
                if((a.allDoctors.get(i).getId()).equals(did)){
                    Doctor d = a.allDoctors.get(i);
                    while(true){
                        boolean found = false;
                        for(int j=0;j<hms.h1.rooms.size();j++){
                            if(!(hms.h1.rooms.get(j).isAvailable)){
                                found = true;
                                System.out.println("Available Rooms : ");
                                System.out.println(hms.h1.rooms.get(j).roomNo);
                            }
                        }
                        if(found == false){
                            System.out.println("No available Rooms here so you create the Room.");
                            System.out.print("Enter the Room Type : ");
                            String type = input.nextLine();
                            Room r = new Room(type);
                            hms.h1.rooms.add(r);
                            hms.h1.updateRoom();
                            continue;
                        }
                        int roomNo = 0;
                        while(true){
                            System.out.print("Enter the Room No : ");
                            try{
                                roomNo = input.nextInt();
                                break;
                            }
                            catch(InputMismatchException e){
                                System.out.println("Invalid data");
                                input.nextLine();
                                continue;
                            }
                        }
                        for(int j=0;j<hms.h1.rooms.size();j++){
                            if((h1.rooms.get(j).roomNo) == roomNo){
                                Room room = h1.rooms.get(i);
                                room.setUnavailable();
                                InPatient Ip = new InPatient(name,age,contact,address,gender,blood,disease,d,room);
                                return Ip;
                            }
                        }
                        System.out.println("Enter correct room no : ");
                    }
                }
            }
            System.out.println("ID not founded.");
        }
    }
    public OutPatient inputOutPatient(){
        Scanner input = new Scanner(System.in);
        HospitalManagementSystem hms = new HospitalManagementSystem();
        System.out.print("Enter the Name : ");
        String name = input.nextLine();
        int age = 0;
        while(true){
            System.out.print("Enter the Age : ");
            try{
                age = input.nextInt();
                break;
            }
            catch(InputMismatchException e){
                System.out.println("Invalid data");
                input.nextLine();
                continue;
            }
        }
        input.nextLine();
        System.out.print("Enter the Contact : ");
        String contact = input.nextLine();
        System.out.print("Enter the address : ");
        String address = input.nextLine();
        char gender;
        while(true){
            System.out.print("Enter the Gender(M/F) : ");
            String gen = input.nextLine().toUpperCase();
            if((gen.length() == 1)&&((gen.equals("M")) || (gen.equals("F")))){
                gender = gen.charAt(0);
                break;
            }
            else{
                System.out.println("Invalid data.");
                continue;
            }
        }
        System.out.print("Enter the Blood Group : ");
        String blood = input.nextLine();
        System.out.print("Enter the Disease : ");
        String disease = input.nextLine();
        System.out.print("Enter the Purpose : ");
        String purpose = input.nextLine();
        while(true){
            System.out.println("Available Doctors :");
            for(int i=0;i<a.allDoctors.size();i++){
                System.out.println(a.allDoctors.get(i).doctorId+" - "+a.allDoctors.get(i).name+"("+a.allDoctors.get(i).special+")");
            }
            System.out.print("Enter the doctor ID : ");
            String did = input.nextLine();
            for(int i=0;i<a.allDoctors.size();i++){
                if((a.allDoctors.get(i).getId()).equals(did)){
                    Doctor d = a.allDoctors.get(i);
                    OutPatient Op = new OutPatient(name,age,contact,address,gender,blood,disease,d,purpose);
                    return Op;
                }
            }
            System.out.println("ID not founded.");
        }
    }
    // public Medicine giveMedicine(){
    //     Scanner input = new Scanner(System.in);
    //     input.nextLine();
    //     System.out.print("Enter the Medicine name : ");
    //     String name = input.nextLine();
    //     int quantity;
    //     while(true){
    //         System.out.print("Enter the Quantity of the Medicine : ");
    //         quantity = input.nextInt();
    //         try{
    //             quantity = input.nextInt();
    //             break;
    //         }
    //         catch(InputMismatchException e){
    //             System.out.println("Invalid data");
    //             input.next();
    //             quantity = 0;
    //             continue;
    //         }
    //     }
    //     double price;
    //     while(true){
    //         System.out.print("Enter the Price of the Medicine : ");
    //         price = input.nextDouble();
    //         try{
    //             price = input.nextInt();
    //             break;
    //         }
    //         catch(InputMismatchException e){
    //             System.out.println("Invalid data");
    //             input.next();
    //             price = 0;
    //             continue;
    //         }
    //     }
    //     Medicine m = new Medicine(name,quantity,price);
    //     return m;
    // }
}