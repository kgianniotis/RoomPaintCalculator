package src;
public class Room{

    double width;
    double length;
    String roomName;

    public Room(double width, double length, String roomName){
        this.width = width;
        this.length = length;
        this.roomName = roomName;
    }

    public void setWidth(double width){
        this.width = width;
    }

    public double getWidth(){
        return width;
    }

    public void setLength(double length){
        this.length = length;
    }

    public double getLength(){
        return length;
    }

    public void setRoomName(String roomName){
        this.roomName = roomName;
    }

    public String getRoomName(){
        return roomName;
    }

    @Override
    public String toString() {
        return "The walls of the " + roomName +
                " room, have a length of " + length +
                " cm and a width of "+ width+" cm." ;
    }
}