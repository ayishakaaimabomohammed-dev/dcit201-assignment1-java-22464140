// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 2: Inheritance (Transport Fares)

public class IntercityBus extends Vehicle {

    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // There is no calculateFare() here on purpose.
    // An intercity bus uses the normal fare from Vehicle.

    // Takes the Vehicle details and adds the company to the end
    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}