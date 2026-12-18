import java.util.Arrays;

public class ParkingLot {
    private final String lotName;
    private final ParkingSpot[] spots;
    private int count;

    public ParkingLot(String lotName, int capacity) {
        if (lotName == null || lotName.isBlank()) {
            throw new IllegalArgumentException("Lot name must not be blank");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.lotName = lotName.trim();
        this.spots = new ParkingSpot[capacity];
        this.count = 0;
    }

    public String getLotName() {
        return lotName;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return spots.length;
    }

    public boolean addSpot(ParkingSpot spot) {
        if (spot == null) {
            throw new IllegalArgumentException("Spot must not be null");
        }
        if (count >= spots.length) {
            return false;
        }
        if (findById(spot.getId()) != null) {
            return false;
        }
        spots[count++] = spot;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    spots[j] = spots[j + 1];
                }
                spots[--count] = null;
                return true;
            }
        }
        return false;
    }

    public ParkingSpot findById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                return spots[i];
            }
        }
        return null;
    }

    public ParkingSpot findByCode(String spotCode) {
        if (spotCode == null || spotCode.isBlank()) {
            return null;
        }
        String normalized = spotCode.trim().toUpperCase();
        for (int i = 0; i < count; i++) {
            if (spots[i].getSpotCode().equals(normalized)) {
                return spots[i];
            }
        }
        return null;
    }

    public int countAvailableSpots() {
        int available = 0;
        for (int i = 0; i < count; i++) {
            if (spots[i].isAvailable()) {
                available++;
            }
        }
        return available;
    }

    public double averageHourlyRate() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += spots[i].getHourlyRate();
        }
        return sum / count;
    }

    public ParkingSpot[] getAvailableSpots() {
        ParkingSpot[] result = new ParkingSpot[countAvailableSpots()];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (spots[i].isAvailable()) {
                result[idx++] = spots[i];
            }
        }
        return result;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Parking lot '" + lotName + "' is empty.");
            return;
        }
        System.out.println("Parking lot '" + lotName + "' (" + count + "/" + spots.length + " spots):");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + spots[i]);
        }
    }

    public ParkingSpot[] getAllSpotsCopy() {
        return Arrays.copyOf(spots, count);
    }
}