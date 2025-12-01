import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;


public class Main {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(25, "HR", "Aysel"),
                new Employee(19, "IT", "Murad"),
                new Employee(19, "Marketing", "Yusif"),
                new Employee(21, "Finance", "Kenan"),
                new Employee(18, "Support", "Nurlan")

        );

        EmployeeHandler handler = new EmployeeHandler();
        Predicate<Employee> filter = employee ->
                employee.getAge() > 20;

        Consumer<Employee> consumer = employee ->
                System.out.println(
                                "Ad" + employee.getName() +
                                "Yas" + employee.getAge() +
                                "Department " + employee.getDepartment()
                );

        handler.processEmployee(employees, filter, consumer);
    }
}