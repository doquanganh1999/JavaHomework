package Bai5;

public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee("Anh", 6000000);
        SalesEmployee salesEmployee = new SalesEmployee("Ly", 6000000, 8);
        SalesEmployee salesEmployee2 = new SalesEmployee("Hang", 6000000, 0);
        employee.salaryTable();
        salesEmployee.salaryTable();
        salesEmployee2.salaryTable();
    }
}
