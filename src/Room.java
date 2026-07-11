package src;

public class Room {

    private double width;
    private double length;
    private double height;
    private String roomName;

    public Room(double width, double length, double height, String roomName) {
        this.width = width;
        this.length = length;
        this.height = height;
        this.roomName = roomName;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomName() {
        return roomName;
    }

    @Override
    public String toString() {
        return "The walls of the " + roomName +
                " room have a length of " + length +
                " cm, a width of " + width +
                " cm, and a height of " + height + " cm.";
    }
}