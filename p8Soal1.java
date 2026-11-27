
class Employee {
    protected String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    void showInfo() {
        System.out.println("Nama   : " + name);
        System.out.println("Posisi : " + getClass().getSimpleName());
        System.out.println("Gaji   : Rp" + String.format("%,.0f", calculateSalary()));
    }
}

class Manager extends Employee {
    private double allowance;

    Manager(String name, double baseSalary, double allowance) {
        super(name, baseSalary);
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return baseSalary + allowance;
    }
}

class Programmer extends Employee {
    private int overtimeHours;

    Programmer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    double calculateSalary() {
        return baseSalary + (overtimeHours * 50000);
    }
}

class Intern extends Employee {
    Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    double calculateSalary() {
        return baseSalary * 0.5; // gaji magang 50%
    }
}

class Salesperson extends Employee {
    private double salesAmount;

    Salesperson(String name, double baseSalary, double salesAmount) {
        super(name, baseSalary);
        this.salesAmount = salesAmount;
    }

    @Override
    double calculateSalary() {
        return baseSalary + (salesAmount * 0.05); // komisi 5%
    }
}

public class p8Soal1 {
    public static void main(String[] args) {
        System.out.println("=== KUIS 1: HIERARCHICAL INHERITANCE (EMPLOYEE) ===\n");
        Employee[] employees = {
            new Manager("erlang", 10000000, 3000000),
            new Programmer("anam", 8000000, 10),
            new Intern(" arsa", 4000000),
            new Salesperson("nasdi", 5000000, 40000000)
        };
        for (Employee e : employees) {
            e.showInfo();
            System.out.println();
        }
    }
}
