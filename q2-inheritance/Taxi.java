// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 2: Inheritance (Transport Fares)

public class Taxi extends Vehicle {

    // A taxi always has room for 4 passengers
    private static final int TAXI_CAPACITY = 4;

    private boolean airConditioned;

    // There is no capacity parameter: we always pass 4 to super(...)
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    // Normal Vehicle fare, then 20% more if the taxi has air conditioning
    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;
        }
        return fare;
    }

    // Takes the Vehicle details and says whether the taxi has A/C
    @Override
    public String getDetails() {
        String ac;
        if (airConditioned) {
            ac = "Yes";
        } else {
            ac = "No";
        }
        return super.getDetails() + " | A/C: " + ac;
    }
}