// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 3: Polymorphism (Staff Payroll)

public class PayrollTest {

    public static void main(String[] args) {

        // One of each type of employee, all stored in one Employee[] array
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Ama Mensah", "E001", 3500);
        staff[1] = new HourlyEmployee("Kofi Boateng", "E002", 20, 180);
        staff[2] = new CommissionEmployee("Esi Owusu", "E003", 1500, 20000, 0.05);
        staff[3] = new Intern("Abena Ofori", "E004");

        // Print each employee. toString() uses each object's own role and pay.
        System.out.println("--- All staff ---");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        // Total payroll
        System.out.println();
        System.out.println("--- Total payroll ---");
        System.out.println("Total: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

        // Both versions of calculateBonus for one employee (Ama)
        System.out.println();
        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.println("Default bonus (10%): GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus of 15%: GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        // describe() for every employee
        System.out.println();
        System.out.println("--- Descriptions ---");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}