package com.example.rediscachingdemo.controller;

import com.example.rediscachingdemo.dto.EmployeeDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;

public interface EmployeeControllerApi {
    @GetMapping
    @Operation(
        summary = "Get all employees",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "List of employees",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = EmployeeDTO.class))
            )
        }
    )
    List<EmployeeDTO> getAllEmployees();

    @GetMapping("/{id}")
    @Operation(
        summary = "Get employee by ID",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Employee found",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = EmployeeDTO.class))
            ),
            @ApiResponse(responseCode = "404", description = "Employee not found")
        }
    )
    EmployeeDTO getEmployeeById(@Parameter(description = "Employee ID") @PathVariable Long id);

    @PostMapping
    @Operation(
        summary = "Create a new employee",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Employee to create",
            required = true,
            content = @Content(schema = @Schema(implementation = EmployeeDTO.class))
        ),
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Employee created",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = EmployeeDTO.class))
            )
        }
    )
    EmployeeDTO createEmployee(@RequestBody EmployeeDTO employeeDTO);

    @PutMapping("/{id}")
    @Operation(
        summary = "Update employee by ID",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Employee to update",
            required = true,
            content = @Content(schema = @Schema(implementation = EmployeeDTO.class))
        ),
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Employee updated",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = EmployeeDTO.class))
            ),
            @ApiResponse(responseCode = "404", description = "Employee not found")
        }
    )
    EmployeeDTO updateEmployee(@PathVariable Long id, @RequestBody EmployeeDTO employeeDTO);

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete employee by ID",
        responses = {
            @ApiResponse(responseCode = "204", description = "Employee deleted"),
            @ApiResponse(responseCode = "404", description = "Employee not found")
        }
    )
    void deleteEmployee(@PathVariable Long id);
}

