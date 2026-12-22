// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 3: Polymorphism (Staff Payroll)

public class HourlyEmployee extends Employee {

    // The first 160 hours are paid at the normal rate
    private static final double NORMAL_HOURS = 160;
    // Extra hours are paid at 1.5 times the rate
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private double hourlyRate;
    private double hoursWorked;

    // An hourly worker has no monthly salary, so we pass 0 to super(...)
    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= NORMAL_HOURS) {
            return hoursWorked * hourlyRate;
        }
        double extraHours = hoursWorked - NORMAL_HOURS;
        double normalPay = NORMAL_HOURS * hourlyRate;
        double overtimePay = extraHours * hourlyRate * OVERTIME_MULTIPLIER;
        return normalPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}