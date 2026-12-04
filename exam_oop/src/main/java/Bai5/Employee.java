package Bai5;

public class Employee {
    private String name;
    private long baseSalary;

    public Employee(String name, long baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public long monthlyPay() {
        return this.baseSalary;
    }

    public void salaryTable() {
        System.out.println("Name: " + this.name);
        System.out.println("Base Salary: " + this.baseSalary);
        System.out.println("Monthly Salary: " + monthlyPay());
    }
}
