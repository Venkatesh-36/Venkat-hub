package HospitalManagementSystem;
import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
public class Hospital{
    ArrayList <Room> rooms = new ArrayList<>();
    String name;
    String address;
    String contact;
    int NoOfAmbulance;
    Admin admin;
    File file3;
    File f5;
    Hospital(String name,String address,String contact,int ambulance,Admin admin){
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.admin = admin;
        NoOfAmbulance = ambulance;
    }
    String displayHospital(){
        return "Hospital Name : "+name+"\nAddress : "+address+"\nContact : "+contact+"\nNumber of Ambulance : "+NoOfAmbulance;
    }
    public void createRoomFile(){
        file3 = new File("Hospital Data");
        f5 = new File(file3,"room.txt");
        try{
            f5.createNewFile();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void addRoom(Room r){
        try{
            FileWriter fw = new FileWriter(f5,true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(r.roomType+","+r.roomNo+","+r.isAvailable+"\n");
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        rooms.add(r);
    }
    public void removeRoom(int num){
        boolean found = false;
        for(int i=0;i<rooms.size();i++){
            if((rooms.get(i).roomNo) == (num) ){
                rooms.remove(i);
                found = true;
                System.out.println("The Room is Removed.");
                break;
            }
        }
        if(found == false){
            System.out.println("The Room is not founded.");
        }
        try{
            FileWriter fw = new FileWriter(f5);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i=0;i<rooms.size();i++){
                bw.write(rooms.get(i).roomType+","+rooms.get(i).roomNo+","+rooms.get(i).isAvailable+"\n");
            }
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void displayallRoom(){
        try{
            FileReader fr = new FileReader(f5);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                System.out.println("Room Type : "+arr[0]+"\n"+
                                   "Room No   : "+arr[1]);
                System.out.println("-----******------");
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void updateArrayRoom(){
        rooms.clear();
        try{
            FileReader fr = new FileReader(f5);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line != null){
                String arr[] = line.split(",");
                boolean avail = Boolean.parseBoolean(arr[2]);
                Room r = new Room(arr[0]);
                r.isAvailable = avail;
                rooms.add(r);
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void updateRoom(){
        try{
            FileWriter fw = new FileWriter(f5);
            BufferedWriter bw = new BufferedWriter(fw);
            for(int i=0;i<rooms.size();i++){
                bw.write(rooms.get(i).roomType+","+rooms.get(i).roomNo+","+rooms.get(i).isAvailable+"\n");
            }
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}