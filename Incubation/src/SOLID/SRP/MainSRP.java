package SOLID.SRP;

public class MainSRP {
    public static void main(String[] args) {
      /*  class Employee{
            public String getDesignation(int employeeID){ // }
                public void updateSalary(int employeeID){ // }
                    public void sendMail () { // }
                    }
                }

       */
        // above code is voilated code for SRP so i updated the code
        Employee emp = new Employee(101, "Alice");

        DesignationService designationService = new DesignationService();
        SalaryService salaryService = new SalaryService();
        MailService mailService = new MailService();

        String designation = designationService.getDesignation(emp.getEmployeeID());
        System.out.println("Designation: " + designation);

        salaryService.updateSalary(emp.getEmployeeID());
        mailService.sendMail("alice@example.com", "Salary Update", "Your salary has been updated.");
    }
}

