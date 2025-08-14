package h11;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;
import static org.tudalgo.algoutils.student.Student.crash;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A {@link Department} manages a list of {@link Employee}s and provides methods to query information about them.
 *
 * @param employees The employees of this department.
 */
public record Department(@DoNotTouch List<Employee> employees) {

    /**
     * Returns the employees of this department.
     *
     * @return the employees
     */
    @Override
    public List<Employee> employees() {
        return this.employees;
    }

    @StudentImplementationRequired
    public List<Position> getListOfPositionsInDepartment() {
        return employees.stream().map(Employee :: getPosition).distinct().collect(Collectors.toList());
    }

    @StudentImplementationRequired
    public List<Employee> filterEmployeeByPosition(Position position) {
        return employees.stream().filter(employee -> employee.getPosition() == position).collect(Collectors.toList());
    }

    @StudentImplementationRequired
    public long getNumberOfEmployeesBySalary(double salary) {
        return employees.stream().filter(employee -> employee.getSalary() >= salary).count();
    }

    @StudentImplementationRequired
    public void adjustSalary(double amount, boolean increase) {
        employees.replaceAll(employee -> {
            double adjustedSalary = increase ? employee.getSalary() + amount : employee.getSalary() - amount;
            return new Employee(employee.getName(), employee.getPosition(), adjustedSalary);
        });
    }
}
