// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 2: Inheritance (Transport Fares)

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    // We pass the first four values up to the IntercityBus constructor
    public VipBus(String registrationNumber, int capacity, double baseFare,
                  String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    // A VIP bus costs 1.5 times the IntercityBus fare.
    // IntercityBus does not have its own calculateFare(), so super.calculateFare(km)
    // gives the normal fare that comes from Vehicle.
    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    // Takes the IntercityBus details (which include the company) and adds Wi-Fi
    @Override
    public String getDetails() {
        String wifi;
        if (hasWifi) {
            wifi = "Yes";
        } else {
            wifi = "No";
        }
        return super.getDetails() + " | Wi-Fi: " + wifi;
    }
}