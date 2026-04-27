/**
 * Represents the carpet cost for a room using aggregation with RoomSize.
 * @author Kamil Ahsan  
 * @version 1.0
 * @since 4/27/2026
 */
public class CarpetCost {

    // cost per square foot field and roomsize cost
    private RoomSize size;
    private double costPerSqFt;

    /**
     * Constructs a CarpetCost using a safe copy of the given RoomSize and a cost per square foot.
     * @param area the RoomSize object describing the room
     * @param cost the price of carpet per square foot
     */
    public CarpetCost(RoomSize area, double cost) {
        size = new RoomSize(area); 
        costPerSqFt = cost;
    }

    /** @return the RoomSize object */
    public RoomSize getSize() { return size; }

    /** @param area the new RoomSize object */
    public void setSize(RoomSize area) { size = new RoomSize(area); }

    /** @return the cost per square foot */
    public double getCostPerSqFt() { return costPerSqFt; }

    /** @param cost the new cost per square foot */
    public void setCostPerSqFt(double cost) { costPerSqFt = cost; }

    /**
     * Calculates and returns the total carpet cost for the room.
     * @return total cost as area times cost per square foot
     */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Returns a formatted string with room details, cost per sq ft, and total cost.
     * @return formatted carpet cost details
     */
    @Override
    public String toString() {
        return size +
               "\nThe cost per sq ft is: $" + String.format("%.2f", costPerSqFt) +
               "\nThe total cost is: $" + String.format("%,.2f", getCost());
    }
}