import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();
        int choice = 0;

        do {
            System.out.println("=======================================");
            System.out.println("|          Choose from the menu       |");
            System.out.println("|-------------------------------------|");
            System.out.println("|  1. Register Employee               |");
            System.out.println("|  2. Print Employee Data             |");
            System.out.println("|  3. Print by Position               |");
            System.out.println("|  4. Print by Contract               |");
            System.out.println("|  5. Exit                            |");
            System.out.println("=======================================");
            System.out.print("--> Choose option: ");

            // Validate menu input
            if (!sc.hasNextInt()) {
                System.out.println("Incorrect input, choose between the offered options!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.println("\n=======================================");
                    System.out.println("|        Select Employee Type         |");
                    System.out.println("|-------------------------------------|");
                    System.out.println("|  1. Full Time Employee              |");
                    System.out.println("|  2. Part Time Employee              |");
                    System.out.println("|  3. Commission Employee             |");
                    System.out.println("|  4. Base Employee with Commission   |");
                    System.out.println("=======================================");
                    System.out.print("--> ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Incorrect input, choose between the offered options!");
                        sc.nextLine();
                        continue;
                    }

                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("First Name: ");
                    String first = sc.nextLine();
                    System.out.print("Last Name: ");
                    String last = sc.nextLine();
                    System.out.print("Social Security Number: ");
                    String ssn = sc.nextLine();

                    Employee emp = null;

                    switch (type) {
                        case 1 -> {
                            System.out.print("Weekly Salary: ");
                            double weeklySalary = sc.nextDouble();
                            emp = new FullTimeEmployee(first, last, ssn, weeklySalary);
                        }
                        case 2 -> {
                            System.out.print("Hourly Wage: ");
                            double wage = sc.nextDouble();
                            System.out.print("Hours Worked: ");
                            int hours = sc.nextInt();
                            emp = new PartTimeEmployee(first, last, ssn, wage, hours);
                        }
                        case 3 -> {
                            System.out.print("Gross Sales: ");
                            double sales = sc.nextDouble();
                            System.out.print("Commission Rate: ");
                            double rate = sc.nextDouble();
                            emp = new CommissionEmployee(first, last, ssn, sales, rate);
                        }
                        case 4 -> {
                            System.out.print("Gross Sales: ");
                            double sales = sc.nextDouble();
                            System.out.print("Commission Rate: ");
                            double rate = sc.nextDouble();
                            System.out.print("Base Salary: ");
                            double base = sc.nextDouble();
                            emp = new BaseCommissionEmployee(first, last, ssn, sales, rate, base);
                        }
                        default -> {
                            System.out.println("Incorrect input, choose between the offered options!");
                            continue;
                        }
                    }

                    if (emp != null) {
                        employees.add(emp);
                        System.out.println("Employee registered successfully!");
                    }
                }

                case 2 -> {
                    System.out.println("\n=======================================");
                    System.out.println("|          Employee Data List         |");
                    System.out.println("=======================================");
                    if (employees.isEmpty()) {
                        System.out.println("No employees registered yet!");
                    } else {
                        for (Employee emp : employees) {
                            System.out.println("---------------------------------------");
                            System.out.println(emp);
                        }
                    }
                    System.out.println("\nPress Enter to continue...");
                    sc.nextLine();
                }

                case 3 -> {
                    System.out.println("\n=======================================");
                    System.out.println("|           Employee Positions        |");
                    System.out.println("=======================================");
                    if (employees.isEmpty()) {
                        System.out.println("No employees registered yet!");
                        System.out.println("\nPress Enter to continue...");
                        sc.nextLine();
                        break;
                    }
                    boolean found = false;
                    for (Employee emp : employees) {
                        if (emp instanceof FullTimeEmployee) {
                            System.out.println(emp.getFirstName() + " " + emp.getLastName() + " - Full-Time Employee");
                            System.out.println("---------------------------------------");
                            found = true;
                        } else if (emp instanceof PartTimeEmployee) {
                            System.out.println(emp.getFirstName() + " " + emp.getLastName() + " - Part-Time Employee");
                            System.out.println("---------------------------------------");
                            found = true;
                        }
                    }
                    if (!found) System.out.println("No position-based employees found!");
                    System.out.println("\nPress Enter to continue...");
                    sc.nextLine();
                }

                case 4 -> {
                    System.out.println("\n=======================================");
                    System.out.println("|          Employee Contracts         |");
                    System.out.println("=======================================");
                    if (employees.isEmpty()) {
                        System.out.println("No employees registered yet!");
                        System.out.println("\nPress Enter to continue...");
                        sc.nextLine();
                        break;
                    }
                    boolean found = false;
                    for (Employee emp : employees) {
                        if (emp instanceof CommissionEmployee && !(emp instanceof BaseCommissionEmployee)) {
                            System.out.println(emp.getFirstName() + " " + emp.getLastName() + " - Seasonal Contract");
                            System.out.println("---------------------------------------");
                            found = true;
                        } else if (emp instanceof BaseCommissionEmployee) {
                            System.out.println(emp.getFirstName() + " " + emp.getLastName() + " - Annual Contract");
                            System.out.println("---------------------------------------");
                            found = true;
                        }
                    }
                    if (!found) System.out.println("No contract-based employees found!");
                    System.out.println("\nPress Enter to continue...");
                    sc.nextLine();
                }

                case 5 -> System.out.println("Exiting program...");

                default -> System.out.println("Incorrect input, choose between the offered options!");
            }

        } while (choice != 5);

        sc.close();
    }
}
