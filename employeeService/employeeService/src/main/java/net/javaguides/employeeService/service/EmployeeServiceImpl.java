package net.javaguides.employeeService.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.AllArgsConstructor;
import net.javaguides.employeeService.Exception.ResourceNotFoundException;
import net.javaguides.employeeService.dto.APIResponse;
import net.javaguides.employeeService.dto.DepartmentDto;
import net.javaguides.employeeService.dto.EmployeeDto;
import net.javaguides.employeeService.dto.OrganizationDto;
import net.javaguides.employeeService.entity.Employee;
import net.javaguides.employeeService.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;


import java.util.Optional;

import java.util.Optional;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeRepository employeeRepository;
    private ModelMapper modelMapper;
    //private RestTemplate restTemplate;
   private WebClient webClient;
    private  APIClient apiClient;
    private static final Logger LOGGER= LoggerFactory.getLogger(EmployeeServiceImpl.class);





    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {

//        Employee employee=new Employee(employeeDto.getId(), employeeDto.getFirstName(),
//                employeeDto.getLastName(), employeeDto.getLastName()
//
//        );

        Employee employee=modelMapper.map(employeeDto,Employee.class);

        Employee savedEmployee= employeeRepository.save(employee);


//        EmployeeDto savedEmployeeDto=new EmployeeDto(savedEmployee.getId(),
//                savedEmployee.getFirstName(), savedEmployee.getLastName(), savedEmployee.getEmail());

        EmployeeDto savedEmployeeDto=modelMapper.map(savedEmployee, EmployeeDto.class);

        return savedEmployeeDto;
    }

   

    @Override
    //@CircuitBreaker(name = "EMPLOYEE-SERVICE", fallbackMethod = "getDefaultDepartment")
    @Retry(name="${spring.application.name}",fallbackMethod = "getDefaultDepartment")
    public APIResponse getEmployeebyId(Long employeeId) {


        LOGGER.info("Inside getEmployeeById() Method");

       Employee employee= employeeRepository.findById(employeeId).
               orElseThrow(()->new ResourceNotFoundException("Employee","id",employeeId));

//       EmployeeDto employeeDto=new EmployeeDto(employee.getId(),
//                                employee.getFirstName(), employee.getLastName(), employee.getEmail());

//       ResponseEntity<DepartmentDto> responseEntity= restTemplate.
//               getForEntity("http://localhost:8080/api/departments/"+employee.getDepartmentCode(), DepartmentDto.class);
      //  DepartmentDto departmentDto=responseEntity.getBody();

       DepartmentDto departmentDto= webClient.get().uri("http://localhost:8080/api/departments/"+employee.getDepartmentCode())
                .retrieve().bodyToMono(DepartmentDto.class).block();

       OrganizationDto organizationDto= webClient.get().uri("http://localhost:8083/api/organizations/"
                        +employee.getOrganizationCode())
                .retrieve().bodyToMono(OrganizationDto.class).block();

//        DepartmentDto departmentDto= webClient.get().uri("http://DEPARTMENT-SERVICE/api/departments/"+employee.getDepartmentCode())
//                .retrieve().bodyToMono(DepartmentDto.class).block();



     //   DepartmentDto departmentDto=apiClient.getDepartmentByCode(employee.getDepartmentCode());
        EmployeeDto employeeDto=modelMapper.map(employee,EmployeeDto.class);

        APIResponse apiResponse=new APIResponse();
        apiResponse.setDepartmentDto(departmentDto);
        apiResponse.setEmployeeDto(employeeDto);
        apiResponse.setOrganizationDto(organizationDto);

        return apiResponse;
    }
    public APIResponse getDefaultDepartment(Long employeeId,Exception exception) {
        LOGGER.info("Inside getDefaultDepartment() Method");

        Employee employee=employeeRepository.findById(employeeId).get();
        EmployeeDto employeeDto=modelMapper.map(employee,EmployeeDto.class);

        DepartmentDto departmentDto=new DepartmentDto();
         departmentDto.setDepartmentName("R&D Department");
         departmentDto.setDepartmentDescription("Research and  DevelopmentDepartment");
         departmentDto.setDepartmentCode("RD001");

        APIResponse apiResponse=new APIResponse();
        apiResponse.setDepartmentDto(departmentDto);
        apiResponse.setEmployeeDto(employeeDto);

        return apiResponse;
    }



    }
