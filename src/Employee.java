
public abstract class Employee {
    protected String name;
    protected String id;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract double calculateMonthlySalary() throws InvalidSalaryException;

    public double printPaySlip() {
        try {
            double salary = calculateMonthlySalary();
            System.out.println("Pay Slip for " + name + " (ID: " + id + ")");
            System.out.println("Monthly Salary: $" + salary);
            System.out.println("------------------------");
            return salary;
        } catch (InvalidSalaryException e) {
            System.out.println("Pay Slip for " + name + " (ID: " + id + ")");
            System.out.println("Error: " + e.getMessage());
            System.out.println("------------------------");
            return 0.0;
        }
    }
}