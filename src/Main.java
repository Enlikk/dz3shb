public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee("Enlik", 1000);


        SalaryCalculator permanentCalculator =
                new PermanentEmployeeCalculator();

        SalaryCalculator contractCalculator =
                new ContractEmployeeCalculator();

        SalaryCalculator internCalculator =
                new InternEmployeeCalculator();

        System.out.println("Permanent salary: " +
                permanentCalculator.calculate(employee));

        System.out.println("Contract salary: " +
                contractCalculator.calculate(employee));

        System.out.println("Intern salary: " +
                internCalculator.calculate(employee));
    }
}
