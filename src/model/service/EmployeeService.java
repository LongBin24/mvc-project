package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {
    EmployeeResponse createEmployee(EmployeeCreateDto employeeCreateDto);
    List<EmployeeResponse> getallEmployee();
}
