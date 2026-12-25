public class ParkingSpotTest {
    public static void main(String[] args) {
        ParkingSpot s1 = new ParkingSpot("A1", "STANDARD", 500.0);
        check("Normal creation sets code and rate", s1.getCode().equals("A1") && s1.getHourlyRate() == 500.0);
        boolean parked = s1.parkVehicle("111AAA01");
        double fee = s1.releaseSpot(2);
        check("Park and release works with fee calculation", parked && fee == 1000.0 && s1.isAvailable());
        ParkingLot lot = new ParkingLot("Test Lot", 3);
        lot.addSpot(s1);
        check("Find by ID finds added spot", lot.findById(s1.getId()) == s1);

        ParkingSpot minRateSpot = new ParkingSpot("M1", "STANDARD", 0.01);
        check("Boundary minimum positive rate accepted", minRateSpot.getHourlyRate() == 0.01);
        ParkingLot emptyLot = new ParkingLot("Empty Lot", 2);
        check("Boundary empty container average rate is 0.0", emptyLot.averageHourlyRate() == 0.0);
        ParkingLot smallLot = new ParkingLot("Small Lot", 1);
        smallLot.addSpot(new ParkingSpot("S1", "EV", 700.0));
        boolean addedWhenFull = smallLot.addSpot(new ParkingSpot("S2", "EV", 700.0));
        check("Boundary full container returns false on add", !addedWhenFull);
        check("Boundary remove existing spot returns true", lot.removeById(s1.getId()) && lot.getCount() == 0);
        boolean caughtNegativeRate = false;
        try {
            new ParkingSpot("X1", "STANDARD", -50.0);
        } catch (IllegalArgumentException e) {
            caughtNegativeRate = true;
        }
        check("Invalid negative hourly rate rejected", caughtNegativeRate);
        boolean caughtZeroHours = false;
        try {
            s1.releaseSpot(0);
        } catch (IllegalArgumentException e) {
            caughtZeroHours = true;
        }
        check("Invalid zero hours rejected", caughtZeroHours);
    }
    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }
}
