class Employee {
    String name;
    int id;
    double salary;

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee Details:");
        System.out.println("Name:" + name);
        System.out.println("EmployeeId:" + id);
        System.out.println("Salary:" + salary);
    }

}
