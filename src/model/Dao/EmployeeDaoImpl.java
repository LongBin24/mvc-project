package model.Dao;

import Db.EmployeeDb;
import model.entities.Employee;

import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao{

    private final EmployeeDb employeeDb;
    public EmployeeDaoImpl(EmployeeDb employeeDb){
    this.employeeDb= employeeDb;
    }
    @Override
    public Employee save(Employee employee) {
       employeeDb.getEmployeeList().add(employee);
       return employee;
    }

    @Override
    public List<Employee> getAll() {
        return employeeDb.getEmployeeList();
    }
}
