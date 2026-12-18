public class ParkingSpot {
    private static int nextId = 1;

    private final int id;
    private String spotCode;
    private String spotType;
    private double hourlyRate;
    private boolean occupied;
    private String licensePlate;

    public ParkingSpot(String spotCode, String spotType, double hourlyRate) {
        this.id = nextId++;
        setSpotCode(spotCode);
        setSpotType(spotType);
        setHourlyRate(hourlyRate);
        this.occupied = false;
        this.licensePlate = null;
    }

    public ParkingSpot(String spotCode, String spotType) {
        this(spotCode, spotType, 500.0);
    }

    public int getId() {
        return id;
    }

    public String getSpotCode() {
        return spotCode;
    }

    public void setSpotCode(String spotCode) {
        if (spotCode == null || spotCode.isBlank()) {
            throw new IllegalArgumentException("Spot code must not be blank");
        }
        this.spotCode = spotCode.trim().toUpperCase();
    }

    public String getSpotType() {
        return spotType;
    }

    public void setSpotType(String spotType) {
        if (spotType == null || spotType.isBlank()) {
            throw new IllegalArgumentException("Spot type must not be blank");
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

    public String getLicensePlate() {
        return licensePlate;
    }

    public boolean isAvailable() {
        return !occupied;
    }

    public boolean parkVehicle(String licensePlate) {
        if (occupied || licensePlate == null || licensePlate.isBlank()) {
            return false;
        }
        this.licensePlate = licensePlate.trim().toUpperCase();
        this.occupied = true;
        return true;
    }

    public double releaseSpot(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Parking hours must be positive");
        }
        if (!occupied) {
            return 0.0;
        }
        double totalFee = hours * hourlyRate;
        this.occupied = false;
        this.licensePlate = null;
        return totalFee;
    }

    @Override
    public String toString() {
        if (occupied) {
            return String.format("ParkingSpot[id=%d, code=%s, type=%s, rate=%.2f, OCCUPIED by %s]",
                    id, spotCode, spotType, hourlyRate, licensePlate);
        }
        return String.format("ParkingSpot[id=%d, code=%s, type=%s, rate=%.2f, AVAILABLE]",
                id, spotCode, spotType, hourlyRate);
    }
}