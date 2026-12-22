// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 3: Polymorphism (Staff Payroll)

public class Employee {

    // private: subclasses must use the getters and methods below
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    // A salaried employee is paid the monthly salary
    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    // We call getRole() and calculatePay() (not the fields) so that every
    // subclass shows its own role and its own pay.
    @Override
    public String toString() {
        return "ID: " + staffId + " | Name: " + name + " | Role: " + getRole()
                + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}