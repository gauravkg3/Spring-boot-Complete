package net.javaguides.employeeService.service;

import net.javaguides.employeeService.dto.APIResponse;
import net.javaguides.employeeService.dto.EmployeeDto;

import java.util.Optional;

public interface EmployeeService {

    EmployeeDto saveEmployee(EmployeeDto employeeDto);
    APIResponse getEmployeebyId(Long employeeId);
}
