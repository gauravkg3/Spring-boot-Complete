package net.javaguides.departmentService.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import net.javaguides.departmentService.Dto.DepartmentDto;
import net.javaguides.departmentService.exception.ErrorDetails;
import net.javaguides.departmentService.exception.ResourceNotFoundException;
import net.javaguides.departmentService.service.DepartmentService;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;


@Tag(
        name="Department Service :DepartmentController",
        description = "Department Controller REST APIs For Department-Service"
)
@RestController
@AllArgsConstructor
@RequestMapping("api/departments")
public class DepartmentController {


    private DepartmentService departmentService;


    @Operation(
            summary = "Save Department REST APIS",
            description = "Save Department REST APIs is used to save department object in a database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status 201 CREATED"
    )
    @PostMapping
    public ResponseEntity<DepartmentDto> saveDepartment(@RequestBody DepartmentDto departmentDto)
    {
       DepartmentDto savedDepartmentDto=departmentService.savedDepartment(departmentDto);
       return  new ResponseEntity<>(savedDepartmentDto, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get Department REST APIS",
            description = "Get Department REST APIs is used to get department object from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 Success"
    )
    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDto> getDepartmentByCode(@PathVariable("id") String departmentCode)
    {
       DepartmentDto departmentDto=departmentService.getDepartmentByCode(departmentCode);

       return  new ResponseEntity<>(departmentDto,HttpStatus.OK);
    }


}
