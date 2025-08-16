class Tester {
      
    public static void main(String[] args) {
      
        PermanentEmployee permanentEmployee = new PermanentEmployee(711211, "Rafael", 1855, 115, 3.5f);
	    permanentEmployee.calculateMonthlySalary();
	    System.out.println("Hi "+permanentEmployee.getEmployeeName()+", your salary is $"+permanentEmployee.getSalary());
	            
	    ContractEmployee contractEmployee = new ContractEmployee(102, "Jennifer", 16, 90);
	    contractEmployee.calculateSalary();
	    System.out.println("Hi "+contractEmployee.getEmployeeName()+", your salary is $"+contractEmployee.getSalary());
	        
	    //Create more objects for testing your code


        PermanentEmployee permanentEmployee1 = new PermanentEmployee(112112, "Jobin", 1999.0, 145.0, 3.0f);
	    permanentEmployee1.calculateMonthlySalary();
        System.out.println("Hi "+permanentEmployee1.getEmployeeName()+", your salary is $"+permanentEmployee1.getSalary());
    }
      
}