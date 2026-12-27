//Jethro Adjei-Anim  22484154  q2 
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1434-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 5.00, true),
            new IntercityBus("AS-4321-22", 50, 20.00, "STC"),
            new VipBus("GW-8765-24", 35, 30.00, "VIP Jeoun", true)
        };

        double km = 20;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }
    }
}