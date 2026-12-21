// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 2: Inheritance (Transport Fares)

public class VehicleTest {

    public static void main(String[] args) {

        // One of each type, all stored in a Vehicle[] array
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina");
        vehicles[1] = new Taxi("GT-5678-24", 10.0, true);
        vehicles[2] = new IntercityBus("GW-4321-24", 50, 40.0, "Golden Coach");
        vehicles[3] = new VipBus("GW-8765-24", 30, 40.0, "Golden Coach", true);

        double km = 20;
        System.out.println("Details and fare for a " + km + " km trip");
        System.out.println();

        // For each vehicle, print its details and its fare.
        // Java picks the right getDetails() and calculateFare() for each object.
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            System.out.println(v.getDetails());
            System.out.println("Fare: GHS " + String.format("%.2f", v.calculateFare(km)));
            System.out.println();
        }
    }
}