package src;
import java.util.ArrayList;
import java.util.Scanner;

//defunct, for testing purposes
public class Main {
    public static Scanner scan = new Scanner(System.in);

    
    public static void main(String[] args){

        ArrayList<Room> house = new ArrayList<>();

        System.out.println("What is the height of the house?");
        double height = scan.nextDouble();
        scan.nextLine();

        System.out.println("How many rooms do you need to calculate?");
        int roomChoice = scan.nextInt();
        scan.nextLine();

        for (int i = 0; i < roomChoice; i++) {

            System.out.println("Enter room name:");
            String name = scan.nextLine();

            System.out.println("Enter width:");
            double width = scan.nextDouble();

            System.out.println("Enter length:");
            double length = scan.nextDouble();
            scan.nextLine();

            Room room = new Room(width, length, name);
            house.add(room);
        }

        House myHouse = new House(height, null);
        double totalArea =0;

        for (Room r : house) {
            double area = myHouse.calculatePaintArea(r, height);
            System.out.println("The " + r.getRoomName() + " room has an area of : " + area);
            totalArea +=area;
        }

        System.out.println("The total area to paint is : " +totalArea+" cm^2");
  
    }
}