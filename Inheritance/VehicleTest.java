public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Accra - Madina"),
            new Taxi("GW-5678-25", 10.00, true),
            new IntercityBus("AS-2345-24", 45, 20.00, "VIP Jeoun"),
            new VipBus("BA-9876-25", 40, 30.00, "STC", true)
        };

        System.out.println("===== TRANSPORT FARE TEST =====");

        for (Vehicle vehicle : vehicles) {
            System.out.println("\n" + vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
        }
    }
}
