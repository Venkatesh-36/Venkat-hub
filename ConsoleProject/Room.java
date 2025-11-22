package HospitalManagementSystem;
public class Room{
    String roomType;
    int roomNo;
    boolean isAvailable;
    static int num = 101+(HospitalManagementSystem.h1.rooms.size());
    Room(String roomType){
        this.roomType = roomType;
        this.roomNo = num++;
        isAvailable = false;
    }
    public String displayRoom(){
        return "Room Type : "+roomType+"\t|\tRoom No : "+roomNo+"\tRoom Available : "+isAvailable;
    }
    public void setAvailable(){
        isAvailable = true;
    }
    public void setUnavailable(){
        isAvailable = false;
    }
}