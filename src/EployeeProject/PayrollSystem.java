package EployeeProject;



public class PayrollSystem {
    public static void main(String[] args) {
        Employee emp1 = new
                FullTimeEmployee(1,1000);
        Employee emp2 = new
                PartTimeEmployee(2, 800);

        System.out.println("Full time Salary: " + emp1.calculateSalary());
        System.out.println("Part time Salary: " + emp2.calculateSalary());
    }
}