// PartTimeEmployee.java
public class PartTimeEmployee extends Employee {
    private double wage;
    private int hours;

    public PartTimeEmployee(String firstName, String lastName, String ssn, double wage, int hours) {
        super(firstName, lastName, ssn);
        this.wage = wage;
        this.hours = hours;
    }

    public double getWage() { return wage; }
    public void setWage(double wage) { this.wage = wage; }

    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }

    @Override
    public double income() {
        return wage * hours;
    }

    @Override
    public String toString() {
        return String.format("Part-time Employee\n%s\nWage: $%.2f; Hours: %d; Income: $%.2f",
                super.toString(), wage, hours, income());
    }
}
