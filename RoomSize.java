import java.util.Scanner;

/**
 * Represents the size of a rectangular room with a name, length, and width.
 * @author Kamil Ahsan  
 * @version 1.0
 * @since 4/27/2026
 */
public class RoomSize {

    // Room's name, length, and width fields
    private String name;
    private double length;
    private double width;

    /**
     * Constructs a RoomSize with a name, length, and width.
     * @param inName the name of the room
     * @param inLen the length of the room in feet
     * @param inWidth the width of the room in feet
     */
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy constructor that creates a new RoomSize from an existing one.
     * @param object2 the RoomSize object to copy
     */
    public RoomSize(RoomSize object2) {
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }

    /** @return the room name */
    public String getName() { return name; }

    /** @param inName the new room name */
    public void setName(String inName) { name = inName; }

    /** @return the room length */
    public double getLength() { return length; }

    /** @param inLen the new room length */
    public void setLength(double inLen) { length = inLen; }

    /** @return the room width */
    public double getWidth() { return width; }

    /** @param inWidth the new room width */
    public void setWidth(double inWidth) { width = inWidth; }

    /**
     * Calculates and returns the area of the room.
     * @return area as length times width
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Returns a formatted string with the room's name, length, width, and area.
     * @return formatted room details
     */
    @Override
    public String toString() {
        return "Room Name: " + name +
               "\nLength: " + length +
               "\nWidth: " + width +
               "\nArea: " + getArea();
    }
}