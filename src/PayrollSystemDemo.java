
public class PayrollSystemDemo {
    public static void main(String[] args) {
        Employee[] employees = {
                new FullTimeEmployee("Alice Johnson", "FT1001", 72000),
                new FullTimeEmployee("Bob Smith", "FT1002", -50000),
                new PartTimeEmployee("Carol Davis", "PT2001", 25.50, 80),
                new PartTimeEmployee("David Brown", "PT2002", -15.00, 40),
                new CommissionEmployee("Eve Wilson", "CM3001", 2000, 5000, 0.10),
                new CommissionEmployee("Frank Miller", "CM3002", 1500, -1000, 0.05)
        };

        for (Employee emp : employees) {
            emp.printPaySlip();
        }
    }
}