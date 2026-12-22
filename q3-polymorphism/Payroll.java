// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 3: Polymorphism (Staff Payroll)

public class Payroll {

    // All the methods here are static, so we can call them without
    // making a Payroll object, for example Payroll.totalPayroll(staff)

    // Adds up the pay of every employee in the array.
    // Each employee works out its own pay when we call calculatePay().
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    // Bonus of 10% of the employee's pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Bonus of any percent, for example calculateBonus(e, 15) is 15% of the pay.
    // This method has the same name as the one above but different parameters
    // (this is called overloading).
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Says something different depending on the kind of employee.
    // "e instanceof HourlyEmployee h" checks the type AND gives us a
    // variable h of that type, so we can use its own methods.
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}