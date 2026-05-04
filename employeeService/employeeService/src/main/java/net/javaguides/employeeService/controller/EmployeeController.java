package net.javaguides.employeeService.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.javaguides.employeeService.Exception.ErrorDetails;
import net.javaguides.employeeService.Exception.ResourceNotFoundException;
import net.javaguides.employeeService.dto.APIResponse;
import net.javaguides.employeeService.dto.EmployeeDto;
import net.javaguides.employeeService.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.filter.OncePerRequestFilter;

import java.time.LocalDateTime;


@Tag(
        name="Employee Service : EmployeeController",
        description = "Employee Controller REST APIs For Employee-Service"
)
@AllArgsConstructor
@RestController
@RequestMapping("api/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    @Operation(
            summary = "Save Employee REST APIS",
            description = "Save Employee REST APIs is used to save Employee object in a database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status 201 CREATED"
    )
    @PostMapping
    @Transactional(rollbackOn = Exception.class)
    public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto)
    {
      EmployeeDto savedEmployeeDto=employeeService.saveEmployee(employeeDto);

      return  new ResponseEntity<>(savedEmployeeDto, HttpStatus.CREATED);
    }

    @Operation(
            summary = "GET Employee REST APIS",
            description = "GET Employee REST APIs is used to GET Employee object from database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 SUCCESS"
    )
    @GetMapping("{id}")
    public  ResponseEntity<APIResponse> getEmployeeById(@PathVariable("id") Long employeeId)
    {
        APIResponse apiResponseDto=employeeService.getEmployeebyId(employeeId);

//        if(employeeDto==null)
//
//        {
//            throw new ResourceNotFoundException(
//                    "Employee","employeeId",employeeId
//            );
//        }


        return new ResponseEntity<>(apiResponseDto,HttpStatus.OK);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleRequestNotFoundException(ResourceNotFoundException resourceNotFoundException
    , WebRequest webRequest)
    {
        ErrorDetails errorDetails=new ErrorDetails(
                LocalDateTime.now(),
                resourceNotFoundException.getMessage(),
                webRequest.getDescription(true),
                "EMPLOYEE_NOT_FOUND"

        );
    return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);

    }
}
