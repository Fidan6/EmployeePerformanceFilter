import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class EmployeeHandler {

    public void processEmployee(List<Employee> employees,
                                Predicate<Employee> filter,
                                Consumer<Employee> consumer) {
        for (Employee employee : employees) {
            if (filter.test(employee)) {
                consumer.accept(employee);
            }
        }
    }

}
