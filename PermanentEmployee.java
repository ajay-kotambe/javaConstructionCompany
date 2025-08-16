public class PermanentEmployee extends Employee {

    private double basicPay;
    private double hra;
    private float experience;

    public PermanentEmployee(int employeeId, String employeeName, double basicPay, double hra, float experience) {
        super(employeeId, employeeName);
        this.basicPay = basicPay;
        this.hra = hra;
        this.experience = experience;
    }

    public void calculateMonthlySalary() {
        double varCom = 0;
        double salary = 0;
        if (this.experience < 3) {
            varCom = basicPay / 100 * 0;
        } else if (this.experience < 5 && this.experience >= 3) {
            varCom =  basicPay / 100 * 5;
        } else if (this.experience < 10 && this.experience >= 5) {
            varCom =  basicPay / 100 * 7;
        } else if (this.experience >= 10) {
            varCom =  basicPay / 100 * 12;
        }
        salary = basicPay + hra + varCom;
        this.setSalary(salary);
        return;
    }

    // ! getters started from here...

    public double getBasicPay() {
        return this.basicPay;
    }

    public double getHra() {
        return this.hra;
    }

    public float getExperience() {
        return this.experience;
    }

    // ! setters started from here...

    public void setBasicPay(double basicPay) {
        this.basicPay = basicPay;
    }

    public void setHra(double hra) {
        this.hra = hra;
    }

    public void setExperience(float experience) {
        this.experience = experience;
    }

}
