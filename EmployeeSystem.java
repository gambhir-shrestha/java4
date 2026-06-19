class Employee {
    private String name;
    private int id;
    protected double baseSalary;
    private static int totalEmployees = 0;
    
    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
        totalEmployees++;
    }
    
    public String getName() {
        return name;
    }
    
    public int getId() {
        return id;
    }
    
    public double getBaseSalary() {
        return baseSalary;
    }
    
    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    
    public double calculateSalary() {
        return baseSalary;
    }
    
    public static int getTotalEmployees() {
        return totalEmployees;
    }
}

class Manager extends Employee {
    private double bonus;
    
    public Manager(String name, int id, double baseSalary, double bonus) {
        super(name, id, baseSalary);
        this.bonus = bonus;
    }
    
    public double getBonus() {
        return bonus;
    }
    
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
}

class Developer extends Employee {
    private double overtimeHours;
    private static final double OVERTIME_RATE = 50.0;
    
    public Developer(String name, int id, double baseSalary, double overtimeHours) {
        super(name, id, baseSalary);
        this.overtimeHours = overtimeHours;
    }
    
    public double getOvertimeHours() {
        return overtimeHours;
    }
    
    public void setOvertimeHours(double overtimeHours) {
        this.overtimeHours = overtimeHours;
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + (overtimeHours * OVERTIME_RATE);
    }
}

public class EmployeeSystem {
    public static void main(String[] args) {
        Employee[] employees = {
            new Manager("Alice Johnson", 101, 75000, 15000),
            new Developer("Bob Smith", 102, 65000, 20),
            new Employee("Charlie Brown", 103, 50000)
        };
        
        System.out.println("Employee Salary Details:\n");
        for (Employee emp : employees) {
            System.out.println("Name: " + emp.getName());
            System.out.println("ID: " + emp.getId());
            System.out.printf("Salary: $%.2f\n", emp.calculateSalary());
            
        }
        
        System.out.println("Total Employees: " + Employee.getTotalEmployees());
    }
}