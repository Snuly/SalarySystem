// FullTimeEmployee.java
public class FullTimeEmployee extends Employee {
    private double weeklySalary;

    public FullTimeEmployee(String firstName, String lastName, String ssn, double weeklySalary) {
        super(firstName, lastName, ssn);
        this.weeklySalary = weeklySalary;
    }

    public double getWeeklySalary() { return weeklySalary; }
    public void setWeeklySalary(double weeklySalary) { this.weeklySalary = weeklySalary; }

    @Override
    public double income() {
        return weeklySalary;
    }

    @Override
    public String toString() {
        return String.format("Full-time Employee\n%s\nWeekly Salary: $%.2f",
                super.toString(), income());
    }
}
