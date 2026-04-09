package EployeeProject;



class PartTimeEmployee extends Employee implements Taxable{
    public PartTimeEmployee(int employeeId, double salary) {
        super(employeeId, salary);
    }
    @Override
    public double calculateSalary(){
        return salary - calculateTax();
    }

    @Override
    public double calculateTax(){
        return salary * 0.05;
    }
}
