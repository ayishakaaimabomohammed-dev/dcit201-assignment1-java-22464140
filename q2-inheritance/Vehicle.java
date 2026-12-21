// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 2: Inheritance (Transport Fares)

public class Vehicle {

    // The rate charged for every kilometre (in GHS)
    public static final double RATE_PER_KM = 1.50;

    // private: only the Vehicle class can use these directly
    private final String registrationNumber;
    private final int capacity;

    // protected: Vehicle and its subclasses can use this directly
    protected double baseFare;

    // Constructor: sets up the details every vehicle has
    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // final: no subclass is allowed to override this method
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    // The normal fare: base fare plus the rate for each kilometre
    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    // Example: Reg: GR-1234-24 | Capacity: 15
    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}