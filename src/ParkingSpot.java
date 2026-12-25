public class ParkingSpot {
    private static int nextId = 1;
    private final int id;
    private String code;
    private String spotType;
    private double hourlyRate;
    private boolean occupied;
    private String vehiclePlate;
    public ParkingSpot(String code, String spotType, double hourlyRate) {
        this.id = nextId;
        nextId++;
        setCode(code);
        setSpotType(spotType);
        setHourlyRate(hourlyRate);
        this.occupied = false;
        this.vehiclePlate = null;
    }
    public ParkingSpot(String code, String spotType) {
        this(code, spotType, 500.0);
    }
    public int getId() {
        return id;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Spot code cannot be empty");
        }
        this.code = code.trim();
    }
    public String getSpotType() {
        return spotType;
    }
    public void setSpotType(String spotType) {
        if (spotType == null || spotType.trim().isEmpty()) {
            throw new IllegalArgumentException("Spot type cannot be empty");
        }
        this.spotType = spotType.trim().toUpperCase();
    }
    public double getHourlyRate() {
        return hourlyRate;
    }
    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate <= 0) {
            throw new IllegalArgumentException("Hourly rate must be positive");
        }
        this.hourlyRate = hourlyRate;
    }
    public boolean isOccupied() {
        return occupied;
    }
    public String getVehiclePlate() {
        return vehiclePlate;
    }
    public boolean isAvailable() {
        return !occupied;
    }
    public boolean parkVehicle(String plate) {
        if (plate == null || plate.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle plate cannot be empty");
        }
        if (occupied) {
            return false;
        }
        this.occupied = true;
        this.vehiclePlate = plate.trim().toUpperCase();
        return true;
    }
    public double releaseSpot(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours must be greater than 0");
        }
        double totalFee = hourlyRate * hours;
        this.occupied = false;
        this.vehiclePlate = null;
        return totalFee;
    }
    @Override
    public String toString() {
        String status;
        if (occupied) {
            status = "OCCUPIED (" + vehiclePlate + ")";
        } else {
            status = "FREE";
        }
        return "Spot #" + id + " [" + code + ", " + spotType + ", " + hourlyRate + " KZT/h, " + status + "]";
    }
}
