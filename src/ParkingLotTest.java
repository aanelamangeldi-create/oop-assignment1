public class ParkingLotTest {
    public static void main(String[] args) {
        int passed = 0;
        int total = 0;

        // 1. Normal: создание места и корректные поля
        total++;
        ParkingSpot s1 = new ParkingSpot("A1", "STANDARD", 500.0);
        if (check("Normal: spot created with valid fields and available",
                s1.getSpotCode().equals("A1")
                        && s1.getSpotType().equals("STANDARD")
                        && s1.getHourlyRate() == 500.0
                        && s1.isAvailable())) {
            passed++;
        }

        // 2. Normal: парковка авто и расчёт стоимости при выезде
        total++;
        boolean parkedOk = s1.parkVehicle("111AAA01");
        double fee = s1.releaseSpot(2);
        if (check("Normal: park vehicle and calculate release fee",
                parkedOk && fee == 1000.0 && s1.isAvailable())) {
            passed++;
        }

        // 3. Normal: добавление, поиск и удаление по ID в ParkingLot
        total++;
        ParkingLot lot = new ParkingLot("Test Lot", 3);
        ParkingSpot s2 = new ParkingSpot("B1", "EV");
        lot.addSpot(s1);
        lot.addSpot(s2);
        boolean foundAndRemoved = lot.findById(s2.getId()) != null
                && lot.removeById(s2.getId())
                && lot.findById(s2.getId()) == null;
        if (check("Normal: add, find and remove spot by ID", foundAndRemoved)) {
            passed++;
        }

        // 4. Boundary: пустой контейнер (средняя ставка 0.0 и удаление несуществующего ID)
        total++;
        ParkingLot emptyLot = new ParkingLot("Empty Lot", 2);
        if (check("Boundary: empty lot average rate is 0.0 and remove returns false",
                emptyLot.averageHourlyRate() == 0.0 && !emptyLot.removeById(999))) {
            passed++;
        }

        // 5. Boundary: заполнение контейнера до максимума и отказ при переполнении
        total++;
        ParkingLot smallLot = new ParkingLot("Small Lot", 1);
        ParkingSpot first = new ParkingSpot("C1", "STANDARD", 300.0);
        ParkingSpot second = new ParkingSpot("C2", "STANDARD", 300.0);
        boolean addedFirst = smallLot.addSpot(first);
        boolean addedSecond = smallLot.addSpot(second);
        if (check("Boundary: full container rejects extra spot",
                addedFirst && !addedSecond && smallLot.getCount() == 1)) {
            passed++;
        }

        // 6. Boundary: повторная парковка на уже занятое место возвращает false
        total++;
        first.parkVehicle("222BBB02");
        boolean doublePark = first.parkVehicle("333CCC03");
        if (check("Boundary: parking on occupied spot returns false", !doublePark)) {
            passed++;
        }

        // 7. Invalid: отрицательная или нулевая ставка выбрасывает IllegalArgumentException
        total++;
        boolean rateRejected = false;
        try {
            new ParkingSpot("D1", "STANDARD", 0.0);
        } catch (IllegalArgumentException e) {
            rateRejected = true;
        }
        if (check("Invalid: non-positive hourly rate throws IllegalArgumentException", rateRejected)) {
            passed++;
        }

        // 8. Invalid: пустой код места или неположительная вместимость парковки
        total++;
        boolean invalidInputsRejected = false;
        try {
            new ParkingSpot("   ", "EV", 400.0);
        } catch (IllegalArgumentException e1) {
            try {
                new ParkingLot("Invalid Lot", 0);
            } catch (IllegalArgumentException e2) {
                invalidInputsRejected = true;
            }
        }
        if (check("Invalid: blank spot code and non-positive capacity throw exception",
                invalidInputsRejected)) {
            passed++;
        }

        System.out.println("\nSummary: " + passed + "/" + total + " checks passed.");
    }

    static boolean check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
        return ok;
    }
}