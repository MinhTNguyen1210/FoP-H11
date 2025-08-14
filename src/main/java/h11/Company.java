package h11;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * A {@link Company} manages a list of {@link Department}s and a list of {@link Warehouse}s and provides
 * methods to query information about them.
 *
 * @param departments The departments of this company.
 * @param warehouses  The warehouses of this company.
 */
public record Company(@DoNotTouch List<Department> departments, @DoNotTouch List<Warehouse> warehouses) {

    /**
     * Creates a new {@link Company} with the given departments and warehouses.
     *
     * @param departments the departments
     * @param warehouses  the warehouses
     */
    @DoNotTouch
    public Company {
    }

    @StudentImplementationRequired
    public List<Employee> getListOfAllEmployee() {
        return departments.stream().flatMap(department -> department.employees().stream()).collect(Collectors.toList());
    }

    @StudentImplementationRequired
    public long getQuantityOfProduct(Product product) {
        return warehouses.stream().flatMap(warehouse -> warehouse.getProducts().stream())
            .filter(product1 -> product1.equals(product)).mapToInt(Product::quantity).sum();
    }

    @StudentImplementationRequired
    public List<String> getFilteredProductNames(List<Predicate<Product>> predicates) {
        return warehouses.stream().flatMap(warehouse -> warehouse.getProducts().stream())
            .filter(product -> predicates.stream().allMatch(predicate -> predicate.test(product)))
            .map(Product::name).collect(Collectors.toList());
    }

    @StudentImplementationRequired
    public List<Product> priceRange(double low, double high) {
        return warehouses.stream().flatMap(warehouse -> warehouse.getProducts().stream())
            .filter(product -> product.price() >= low && product.price() <= high).sorted(Comparator.comparingDouble(Product::price))
            .collect(Collectors.toList());
    }

    @StudentImplementationRequired
    public List<String> getEmployeesSortedByName() {
        return departments.stream().flatMap(department -> department.employees().stream()).map(employee -> {
            String[] nameParts = employee.getName().split(" ");
            return nameParts.length == 2 ? nameParts[1] + ", " + nameParts[0] : employee.getName();
        }).sorted().collect(Collectors.toList());
    }

    @StudentImplementationRequired
    public List<String> getAllProductsByType(ProductType type, int numberOfProducts) {
        return warehouses.stream().flatMap(warehouse -> warehouse.getProducts().stream())
            .filter(product -> product.type() == type).sorted(Comparator.comparingDouble(Product::price).reversed()).limit(numberOfProducts)
            .map(product -> String.format("%s: %.2f", product.name(), product.price())).collect(Collectors.toList());
    }

    @Override
    public List<Department> departments() {
        return departments;
    }

    @Override
    public List<Warehouse> warehouses() {
        return warehouses;
    }
}
