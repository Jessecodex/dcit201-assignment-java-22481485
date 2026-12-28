// Name: Gyimah Jesse Kofi
// Student ID: 22481485
// Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1000-24", 5, 5.0),
            new Trotro("GR-1234-24", 15, 3.0, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.0, true),
            new IntercityBus("AS-2222-22", 45, 20.0, "STC"),
            new VipBus("GT-3333-25", 30, 20.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
