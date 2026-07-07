package src;
public class House{

    Room room;
    double height;

    public House(double height, Room room) {
        this.height = height;
        this.room = room;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public double calculatePaintArea(Room room, double height){
        return ((room.getLength()*2*height)+(room.getWidth()*2*height));
    }

    
}