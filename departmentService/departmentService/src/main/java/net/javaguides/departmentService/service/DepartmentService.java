package net.javaguides.departmentService.service;

import net.javaguides.departmentService.Dto.DepartmentDto;

public interface DepartmentService {

     DepartmentDto savedDepartment(DepartmentDto departmentDto);
     DepartmentDto getDepartmentByCode(String departmentCode);
}
