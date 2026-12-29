package collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Employee implements Comparable<Employee> {

    private final String name;
    private final long salary;

    public Employee(String name, long salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public long getSalary() {
        return salary;
    }

    @Override
    public int compareTo(Employee other) {
        return name.compareTo(other.name);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Employee other && salary == other.salary && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, salary);
    }

    @Override
    public String toString() {
        return name + "(" + salary + ")";
    }

    public static List<Employee> bySalaryThenName(List<Employee> list) {
        List<Employee> result = new ArrayList<>(list);
        
        result.sort(Comparator.comparingLong(Employee::getSalary).reversed()
                .thenComparing(Employee::getName));

        return result;
    }
}
