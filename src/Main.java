public class Main {
    public static void main(String[] args) {
        ParkingSpot spotA1 = new ParkingSpot("A1", "STANDARD");
        System.out.println(spotA1);

        boolean parked = spotA1.park("777ABC01");
        System.out.println("Parked: " + parked + " -> " + spotA1);

        String leftVehicle = spotA1.leave();
        System.out.println("Left: " + leftVehicle + " -> " + spotA1);
    }
}