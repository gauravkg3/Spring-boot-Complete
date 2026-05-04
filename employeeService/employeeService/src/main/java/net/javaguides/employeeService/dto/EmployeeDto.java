package net.javaguides.employeeService.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(

        description = "EmployeeDto Model Information"
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {

    private Long id;
    @Schema(

            description = "Employee firstName"
    )
    private String firstName;
    @Schema(

            description = "Employee lastName"
    )
    private String lastName;
    @Schema(

            description = "Employee email"
    )
    private String email;
    @Schema(

            description = "Employee's Department Code"
    )
    private String departmentCode;
    @Schema(

            description = "Employee's Organization Code"
    )
    private String organizationCode;

}
