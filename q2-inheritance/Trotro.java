// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 2: Inheritance (Transport Fares)

public class Trotro extends Vehicle {

    // A trotro charges 0.80 for every kilometre (instead of 1.50)
    private static final double TROTRO_RATE_PER_KM = 0.80;

    private String route;

    // The first line must call super(...) to set up the Vehicle part
    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    // Trotro fare: baseFare + 0.80 * km
    // baseFare is protected in Vehicle, so we can use it directly here
    @Override
    public double calculateFare(double km) {
        return baseFare + TROTRO_RATE_PER_KM * km;
    }

    // Takes the Vehicle details and adds the route to the end
    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}