public class ContractEmployee extends Employee {
    private double wages;
    private float hoursWorked;

    public ContractEmployee(int employeeId, String name, double wages, float hoursWorked) {
        super(employeeId, name);
        this.wages = wages;
        this.hoursWorked = hoursWorked;
    }

    public void calculateSalary() {
        this.setSalary(hoursWorked * wages);
    }

    // ! getters started from here...

    public double getWages() {
        return this.wages;
    }

    public float getHoursWorked() {
        return this.hoursWorked;
    }

    // ! setters started from here...

    public void setWages(double wages) {
        this.wages = wages;
    }

    public void setHoursWorked(float hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

}
