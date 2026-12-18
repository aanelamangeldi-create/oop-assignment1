public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot("AITU Central Parking", 4);

        // Проверка пустого контейнера
        lot.printAll();
        System.out.println("Average rate (empty): " + lot.averageHourlyRate());
        System.out.println();

        // Создание мест (используем оба конструктора)
        ParkingSpot spot1 = new ParkingSpot("A1", "STANDARD", 600.0);
        ParkingSpot spot2 = new ParkingSpot("A2", "EV", 800.0);
        ParkingSpot spot3 = new ParkingSpot("B1", "HANDICAPPED"); // ставка по умолчанию 500.0
        ParkingSpot spot4 = new ParkingSpot("B2", "STANDARD", 400.0);
        ParkingSpot extraSpot = new ParkingSpot("C1", "STANDARD", 550.0);

        // Добавление мест в парковку
        System.out.println("Add A1: " + lot.addSpot(spot1));
        System.out.println("Add A2: " + lot.addSpot(spot2));
        System.out.println("Add B1: " + lot.addSpot(spot3));
        System.out.println("Add B2: " + lot.addSpot(spot4));
        // Попытка добавить в заполненный контейнер
        System.out.println("Add C1 (when full): " + lot.addSpot(extraSpot));
        System.out.println();

        // Вывод всех мест
        lot.printAll();
        System.out.println();

        // Поиск и методы поведения (парковка и освобождение)
        ParkingSpot found = lot.findByCode("A1");
        System.out.println("Found by code A1: " + found);
        System.out.println("Park 777ABC01 on A1: " + found.parkVehicle("777ABC01"));
        System.out.println("Try park another car on A1: " + found.parkVehicle("123XYZ02"));
        System.out.println("After parking: " + found);

        double fee = found.releaseSpot(3);
        System.out.println("Released A1 after 3 hours. Fee: " + fee + " KZT");
        System.out.println("After release: " + found);
        System.out.println();

        // Паркуем машину на A2, чтобы проверить статистику и фильтр
        spot2.parkVehicle("555EV01");
        System.out.println("Available spots count: " + lot.countAvailableSpots());
        System.out.printf("Average hourly rate: %.2f KZT%n", lot.averageHourlyRate());
        System.out.println("Available spots list:");
        for (ParkingSpot s : lot.getAvailableSpots()) {
            System.out.println("  " + s);
        }
        System.out.println();

        // Удаление по ID
        int idToRemove = spot3.getId();
        System.out.println("Remove spot B1 (id=" + idToRemove + "): " + lot.removeById(idToRemove));
        System.out.println("Find removed id=" + idToRemove + ": " + lot.findById(idToRemove));
        lot.printAll();
        System.out.println();

        // Проверка валидации через try/catch
        try {
            new ParkingSpot("D1", "STANDARD", -100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid rate: " + e.getMessage());
        }

        try {
            spot1.releaseSpot(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid hours: " + e.getMessage());
        }
    }
}