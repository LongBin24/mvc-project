package Db;

import model.entities.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDb {

    private final List<Employee> employeeList;

    public EmployeeDb() {
        employeeList = new ArrayList<>(){{
            add(new Employee(
                    "Reach Naldo", 2000.00, LocalDate.now()
            ));
            add(new Employee(
                    "Chorvorn", 3000.55, LocalDate.now().minusDays(7)
            ));
            add(new Employee(
                    "Sothea", 5500.00, LocalDate.now().minusMonths(2)
            ));
        }};
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

}
