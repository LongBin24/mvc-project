package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import exception.EmployeeException;
import mapper.EmployeeMapper;
import model.Dao.EmployeeDao;
import model.entities.Employee;

import java.time.LocalDate;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeDao Dao;
    private final EmployeeMapper Mapper;
    public EmployeeServiceImpl(EmployeeDao Dao, EmployeeMapper Mapper){
        this.Dao = Dao;
        this.Mapper = Mapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateDto employeeCreateDto) {
        if(employeeCreateDto.fullName().isBlank()){
            throw new EmployeeException("Name can't be blank");
        }
        if(employeeCreateDto.hireDate().isBefore(LocalDate.now().minusYears(18))){
            throw new EmployeeException("Employee can't be below 18!! ");
        }

        Employee employee = Mapper.fromEmployeeCreateDto(employeeCreateDto);
        Employee savedEmployee = Dao.save(employee);
        return Mapper.toEmployeeResponse(savedEmployee);
    }

    @Override
    public List<EmployeeResponse> getallEmployee() {
        return Dao.getAll().stream()
                .map(Mapper::toEmployeeResponse)
//                .map(Mapper->Mapper.toEmployeeResponse)
                .toList();
    }
}
