package net.javaguides.departmentService.service;

import lombok.AllArgsConstructor;
import net.javaguides.departmentService.Dto.DepartmentDto;
import net.javaguides.departmentService.entity.Department;
import net.javaguides.departmentService.exception.ResourceNotFoundException;
import net.javaguides.departmentService.repository.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService{

    private DepartmentRepository departmentRepository;
    private ModelMapper modelMapper;


    @Override
    public DepartmentDto savedDepartment(DepartmentDto departmentDto) {

//        Department department=new Department(departmentDto.getId(),
//                departmentDto.getDepartmentName(),departmentDto.getDepartmentDescription(),departmentDto.getDepartmentCode());
        Department department=modelMapper.map(departmentDto,Department.class);



        Department savedDepartment = departmentRepository.save(department);
//
//        DepartmentDto savedDepartmentDto=new DepartmentDto(savedDepartment.getId(),
//                savedDepartment.getDepartmentName(), savedDepartment.getDepartmentDescription(),
//                savedDepartment.getDepartmentCode());

        DepartmentDto savedDepartmentDto=modelMapper.map(savedDepartment,DepartmentDto.class);
        return savedDepartmentDto;
    }

    @Override
    public DepartmentDto getDepartmentByCode(String departmentCode) {

       Department department=departmentRepository.findByDepartmentCode(departmentCode).
               orElseThrow(()->new ResourceNotFoundException("Department","departmentCode",departmentCode));

//       DepartmentDto departmentDto=new DepartmentDto(department.getId(),
//               department.getDepartmentName(), department.getDepartmentDescription(), department.getDepartmentCode());

        DepartmentDto departmentDto=modelMapper.map(department,DepartmentDto.class);

        return departmentDto;
    }
}
