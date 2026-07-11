package src;

public class House {

    public double calculatePaintArea(Room room) {
        return (room.getLength() * 2 * room.getHeight())
             + (room.getWidth() * 2 * room.getHeight());
    }
}