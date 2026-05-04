package net.javaguides.organizationService.organizationService.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import net.javaguides.organizationService.organizationService.dto.OrganizationDto;
import net.javaguides.organizationService.organizationService.service.OrganizationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@Tag(
        name="Organization Service : OrganizationController",
        description = "Organization Controller REST APIs For Organization-Service"
)
@RestController
@RequestMapping("/api/organizations")
@AllArgsConstructor
public class OrganizationController {


    private OrganizationService organizationService;


    @Operation(
            summary = "Save Organization REST APIS",
            description = "Save Organization REST APIs is used to save Organization object in a database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status 201 CREATED"
    )
    @PostMapping
    public ResponseEntity<OrganizationDto> savedOrganization(@RequestBody OrganizationDto organizationDto)
    {
        OrganizationDto savedOrganization= organizationService.saveOrganization(organizationDto);
        return new ResponseEntity<>(savedOrganization, HttpStatus.CREATED);
    }

    @Operation(
            summary = "GET Organization REST APIS",
            description = "GET Organization REST APIs is used to GET Organization object from database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 SUCCESS"
    )
    @GetMapping("{code}")
    public ResponseEntity<OrganizationDto> getOrganizationByCode(@PathVariable("code") String organizationCode)
    {
        OrganizationDto organizationDto= organizationService.getOrganizationByCode(organizationCode);
        return  new ResponseEntity<>(organizationDto,HttpStatus.OK);

    }
}
