// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 3: Polymorphism (Staff Payroll)

public class Intern extends Employee {

    // Every intern gets the same fixed stipend
    private static final double STIPEND = 1200;

    // We pass the stipend to super(...), so Employee.calculatePay() returns it
    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    // Only getRole() is overridden. calculatePay() is inherited.
    @Override
    public String getRole() {
        return "Intern";
    }
}