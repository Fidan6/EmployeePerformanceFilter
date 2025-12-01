public class Employee {
    private String name;
    private String department;
    private int age;

    public Employee(int age, String department, String name) {
        this.age = age;
        this.department = department;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public String getName() {
        return name;
    }
}
