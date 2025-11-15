// BaseCommissionEmployee.java
public class BaseCommissionEmployee extends CommissionEmployee {
    private double baseSalary;

    public BaseCommissionEmployee(String firstName, String lastName, String ssn,
                                  double grossSales, double commissionRate, double baseSalary) {
        super(firstName, lastName, ssn, grossSales, commissionRate);
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    @Override
    public double income() {
        return getBaseSalary() * 1.10 + super.income(); // 10% bonus + commission
    }

    @Override
    public String toString() {
        return String.format("Base Commission Employee\n%s\nBase Salary: $%.2f; Total Income: $%.2f",
                super.toString(), baseSalary, income());
    }
}
