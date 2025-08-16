class Employee {

    // Implement your code here

    private int employeeId;
    private String employeeName;
    private double salary;

    public Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    // ! getters started from here...

    public int getEmployeeId() {
        return this.employeeId;
    }

    public String getEmployeeName() {
        return this.employeeName;
    }

    public double getSalary() {
        return this.salary;
    }

    // ! setters started from here...
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }

    

    // Uncomment the below method after implementation before verifying
    // DO NOT MODIFY THE METHOD

    public String toString() {
        return "Employee\nemployeeId: " + this.getEmployeeId() + "\nemployeeName: " + this.getEmployeeName()
                + "\nsalary: " + this.getSalary();
    }

}

// class Tester {

// public static void main(String[] args) {

// // PermanentEmployee permanentEmployee = new PermanentEmployee(711211,
// "Rafael", 1855, 115, 3.5f);
// // permanentEmployee.calculateMonthlySalary();
// // System.out.println(
// // "Hi " + permanentEmployee.getEmployeeName() + ", your salary is $" +
// permanentEmployee.getSalary());

// // ContractEmployee contractEmployee = new ContractEmployee(102, "Jennifer",
// 16, 90);
// // contractEmployee.calculateSalary();
// // System.out.println(
// // "Hi " + contractEmployee.getEmployeeName() + ", your salary is $" +
// contractEmployee.getSalary());

// // Create more objects for testing your code
// }

// }