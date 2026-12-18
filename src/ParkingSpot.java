public class ParkingSpot {
    private final String spotId;
    private final String spotType; // например: "STANDARD", "EV", "HANDICAPPED"
    private boolean occupied;
    private String licensePlate;

    public ParkingSpot(String spotId, String spotType) {
        if (spotId == null || spotId.isBlank()) {
            throw new IllegalArgumentException("Spot ID must not be blank");
        }
        if (spotType == null || spotType.isBlank()) {
            throw new IllegalArgumentException("Spot type must not be blank");
        }
        this.spotId = spotId.trim();
        this.spotType = spotType.trim().toUpperCase();
        this.occupied = false;
        this.licensePlate = null;
    }

    public String getSpotId() {
        return spotId;
    }

    public String getSpotType() {
        return spotType;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public boolean isAvailable() {
        return !occupied;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public boolean park(String licensePlate) {
        if (occupied || licensePlate == null || licensePlate.isBlank()) {
            return false;
        }
        this.licensePlate = licensePlate.trim().toUpperCase();
        this.occupied = true;
        return true;
    }

    public String leave() {
        if (!occupied) {
            return null;
        }
        String departedPlate = this.licensePlate;
        this.licensePlate = null;
        this.occupied = false;
        return departedPlate;
    }

    @Override
    public String toString() {
        if (occupied) {
            return String.format("ParkingSpot[%s, %s, OCCUPIED by %s]", spotId, spotType, licensePlate);
        }
        return String.format("ParkingSpot[%s, %s, AVAILABLE]", spotId, spotType);
    }
}