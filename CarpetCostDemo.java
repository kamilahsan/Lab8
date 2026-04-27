import java.util.Scanner;

/**
 * Demonstrates the CarpetCost and RoomSize classes by calculating carpet costs for two rooms.
 * @author Kamil Ahsan  
 * @version 1.0
 * @since 4/272026
 */
public class CarpetCostDemo {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        // - Master Room
        System.out.print("Enter Room Name: ");
        String name1 = keyboard.nextLine();

        System.out.print("Enter room length: ");
        double length1 = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        double width1 = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        double cost1 = keyboard.nextDouble();

        // Clear leftover 
        String leftover = keyboard.nextLine();

        // Build masterRoom using a temp RoomSize 
        RoomSize temp = new RoomSize(name1, length1, width1);
        CarpetCost masterRoom = new CarpetCost(temp, cost1);

        System.out.println();
        System.out.println(masterRoom);
        System.out.println();

        // -Living Room
        System.out.print("Enter Room Name: ");
        String name2 = keyboard.nextLine();

        System.out.print("Enter room length: ");
        double length2 = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        double width2 = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        double cost2 = keyboard.nextDouble();

        // Build livingRoom by passing a new RoomSize 
        CarpetCost livingRoom = new CarpetCost(new RoomSize(name2, length2, width2), cost2);

        System.out.println();
        System.out.println(livingRoom);

        keyboard.close();
    }
}