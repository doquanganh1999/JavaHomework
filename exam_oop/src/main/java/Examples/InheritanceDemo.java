package Examples;

public class InheritanceDemo {
    public static void main(String[] args) {
        SalesEmployee salesEmployee = new SalesEmployee("Lan", 3);
        System.out.println(salesEmployee.getName());
        System.out.println(salesEmployee.getSales());
    }
}

class Employee {
    private final String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class SalesEmployee extends Employee {
    private final int sales;

    public SalesEmployee(String name, int sales) {
        super(name);
        this.sales = sales;
    }

    public int getSales() {
        return sales;
    }
}