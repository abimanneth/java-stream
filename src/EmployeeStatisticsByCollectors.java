import java.util.*;
import java.util.stream.Collectors;

public class EmployeeStatisticsByCollectors {
    public static void main(String[] args) {
        System.out.println("// find average salary by department");
        System.out.println("// partition adults by age age >= 18");
        System.out.println("// sort the names by department");
        System.out.println("// fetch count and average salary");
        System.out.println("// list the top n earners from the employee list");

        System.out.println("irst create an employee record/class");
        record Employee(String name, int age, double salary, String department){
            public String getDepartment() {
                return this.department;
            }
            public double getSalary() {
                return this.salary;
            }
            public int getAge() {
                return this.age;
            }
            public String getName() {
                return this.name;
            }
        }
        System.out.println("Find the average salary by department");
        List<Employee> employees = Arrays.asList(
                new Employee("A",30,25_000d,"Tax"),
                new Employee("B",25, 20_000d,"Tax"),
                new Employee("C",17,1_000d,"Clerk"),
                new Employee("D",28,20_000d,"Clerk"),
                new Employee("E",45,50_000d,"Accounts"),
                new Employee("F",50,55_000d,"Sales")
        );

        Map<String, Double> averageSalaryByDepartment = employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(averageSalaryByDepartment);
        Map<Boolean, List<String>> paritionByAge = employees
                .stream()
                .collect(Collectors.partitioningBy(employee -> employee.getAge() >= 18, Collectors.mapping(Employee::getName, Collectors.toList())));
        List<String> employeesSortedByAgeGt18 = paritionByAge.get(true);
        System.out.println(employeesSortedByAgeGt18);
        List<String> employeesSortedByAgeLt18 = paritionByAge.get(false);
        System.out.println(employeesSortedByAgeLt18);

        Map<String, ArrayList<String>> collect = employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(String.CASE_INSENSITIVE_ORDER)), ArrayList::new))));
        System.out.println(collect);
        String collect1 = employees
                .stream()
                .collect(Collectors.teeing(Collectors.counting(), Collectors.averagingDouble(Employee::getSalary), (count, averageSalary) -> count + ":::" + averageSalary));
        System.out.println(collect1);

        List<String> topEmployeeWithSalaries = employees.stream()
                                                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                                        .limit(3)
                                                        .map(employee -> String.format("Name:%s Salary:%.2f",employee.getName(),employee.getSalary()))
                                                        .toList();
        System.out.println(topEmployeeWithSalaries);
    }
}
