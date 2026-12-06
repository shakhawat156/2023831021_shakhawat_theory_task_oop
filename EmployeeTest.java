class Employee {
    String name;
  int id;
    String department;
    void calculatePay() {
      System.out.println("employee payment");
    }
}
class FullTimeEmployee extends Employee {
    double fixedSalary;
    @Override
    void calculatePay() {
      System.out.println("salary: " + fixedSalary);
    }
}
class PartTimeEmployee extends Employee {
    double hourlyRate;
  int hoursWorked;
    @Override
    void calculatePay() {
        double salary = hourlyRate * hoursWorked;
      System.out.println("salary: " + salary);
    }
}
class ContractEmployee extends Employee {
    String projectName;
  double contractAmount;
    @Override
    void calculatePay() {
      System.out.println("project: " + projectName);
        System.out.println("payment: " + contractAmount);
    }
}
public class EmployeeTest {
    public static void main(String[] args) {
      FullTimeEmployee f = new FullTimeEmployee();
        f.name = "rahim";
      f.fixedSalary = 30000;
        PartTimeEmployee p = new PartTimeEmployee();
      p.name = "karim";
        p.hourlyRate = 200;
      p.hoursWorked = 50;
        ContractEmployee c = new ContractEmployee();
      c.name = "hasan";
        c.projectName = "website";
      c.contractAmount = 50000;
        f.calculatePay();
      p.calculatePay();
        c.calculatePay();
    }
}
