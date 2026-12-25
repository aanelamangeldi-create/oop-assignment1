public class ParkingLot {
    private String name;
    private ParkingSpot[] spots;
    private int count;
    public ParkingLot(String name, int capacity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Parking lot name cannot be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.name = name.trim();
        this.spots = new ParkingSpot[capacity];
        this.count = 0;
    }
    public String getName() {
        return name;
    }
    public int getCount() {
        return count;
    }
    public int getCapacity() {
        return spots.length;
    }
    public boolean addSpot(ParkingSpot spot) {
        if (spot == null) {
            throw new IllegalArgumentException("Spot cannot be null");
        }
        if (count >= spots.length) {
            return false;
        }
        spots[count] = spot;
        count++;
        return true;
    }
    public ParkingSpot findById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                return spots[i];
            }
        }
        return null;
    }
    public ParkingSpot findByCode(String code) {
        if (code == null) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            if (spots[i].getCode().equalsIgnoreCase(code.trim())) {
                return spots[i];
            }
        }
        return null;
    }
    public boolean removeById(int id) {
        int index = -1;
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return false;
        }
        for (int i = index; i < count - 1; i++) {
            spots[i] = spots[i + 1];
        }
        spots[count - 1] = null;
        count--;
        return true;
    }
    public int countAvailableSpots() {
        int freeCount = 0;
        for (int i = 0; i < count; i++) {
            if (spots[i].isAvailable()) {
                freeCount++;
            }
        }
        return freeCount;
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
        int freeCount = countAvailableSpots();
        ParkingSpot[] result = new ParkingSpot[freeCount];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (spots[i].isAvailable()) {
                result[index] = spots[i];
                index++;
            }
        }
        return result;
    }
    public void printAll() {
        if (count == 0) {
            System.out.println("Parking lot \"" + name + "\" is empty.");
            return;
        }
        System.out.println("Parking lot \"" + name + "\" (" + count + "/" + spots.length + "):");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + spots[i]);
        }
    }
}
