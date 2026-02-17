abstract class Employee {
    private int employeeId;
    private String employeeName;

    protected double basicSalary;
    protected double updatedSalary;

    public Employee(int employeeId, String employeeName, double basicSalary){
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
        this.updatedSalary = basicSalary;
    }

    public abstract void calculateSalary();

    public void displayDetails(){
        System.out.println("\nEmployee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Updated Salary: " + updatedSalary);
    }
}

class FullTimeEmployee extends Employee {
    private static double incrementRate = 0.50; // 50%

    public FullTimeEmployee(int employeeId, String employeeName, double basicSalary){
        super(employeeId, employeeName, basicSalary);
    }

    @Override
    public void calculateSalary(){
        updatedSalary = basicSalary + (basicSalary * incrementRate);
    }
}

class InternEmployee extends Employee {
    private static double incrementRate = 0.25; // 25%

    public InternEmployee(int employeeId, String employeeName, double basicSalary){
        super(employeeId, employeeName, basicSalary);
    }

    @Override
    public void calculateSalary() {
        updatedSalary = basicSalary + (basicSalary * incrementRate);
    }
}

public class Assignment2 {
    public static void main(String[] args){
        Employee[] employeeList = new Employee[4];

        employeeList[0] = new FullTimeEmployee(101, "Prakul", 50000);
        employeeList[1] = new InternEmployee(102, "Aditya", 20000);
        employeeList[2] = new FullTimeEmployee(103, "Dana", 60000);
        employeeList[3] = new InternEmployee(104, "Mona", 25000);

        for (Employee employee : employeeList) {
            employee.calculateSalary();
            employee.displayDetails();
        }
    }
}
