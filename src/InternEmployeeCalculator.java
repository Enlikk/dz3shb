public class InternEmployeeCalculator implements SalaryCalculator {

    @Override
    public double calculate(Employee employee) {
        return employee.getBaseSalary() * 0.8;
    }
}
