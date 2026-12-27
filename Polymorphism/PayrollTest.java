public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Daniel Mensah", "S001", 5000.00),
            new HourlyEmployee("Ama Asante", "H001", 25.00, 170),
            new CommissionEmployee("Kojo Boateng", "C001", 2000.00, 10000.00, 0.05),
            new Intern("Akosua Owusu", "I001")
        };

        System.out.println("===== STAFF PAYROLL TEST =====");

        // Print each employee
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Total payroll
        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Bonus calculations
        System.out.printf("%n10%% Bonus for Commission Employee: GHS %.2f%n",
                Payroll.calculateBonus(staff[2]));

        System.out.printf("15%% Bonus for Commission Employee: GHS %.2f%n",
                Payroll.calculateBonus(staff[2], 15));

        // Describe each employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}
