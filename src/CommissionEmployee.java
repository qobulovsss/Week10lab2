
public class CommissionEmployee extends Employee {
    private double baseSalary;
    private double salesAmount;
    private double commissionRate;

    public CommissionEmployee(String name, String id, double baseSalary, double salesAmount, double commissionRate) {
        super(name, id);
        this.baseSalary = baseSalary;
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateMonthlySalary() throws InvalidSalaryException {
        if (baseSalary < 0) {
            throw new InvalidSalaryException("Base salary cannot be negative. Received: " + baseSalary);
        }
        if (salesAmount < 0) {
            throw new InvalidSalaryException("Sales amount cannot be negative. Received: " + salesAmount);
        }
        if (commissionRate < 0) {
            throw new InvalidSalaryException("Commission rate cannot be negative. Received: " + commissionRate);
        }
        return baseSalary + (salesAmount * commissionRate);
    }
}