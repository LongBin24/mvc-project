package model.Dao;

import model.entities.Employee;

import java.util.List;

public interface EmployeeDao {
    Employee save(Employee employee);
    List<Employee> getAll();
}
