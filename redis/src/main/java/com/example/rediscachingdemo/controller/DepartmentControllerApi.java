package com.example.rediscachingdemo.controller;

import com.example.rediscachingdemo.dto.DepartmentDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;

public interface DepartmentControllerApi {
    @GetMapping
    @Operation(
        summary = "Get all departments",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "List of departments",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = DepartmentDTO.class))
            )
        }
    )
    List<DepartmentDTO> getAllDepartments();

    @GetMapping("/{id}")
    @Operation(
        summary = "Get department by ID",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Department found",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = DepartmentDTO.class))
            ),
            @ApiResponse(responseCode = "404", description = "Department not found")
        }
    )
    DepartmentDTO getDepartmentById(@Parameter(description = "Department ID") @PathVariable Long id);

    @PostMapping
    @Operation(
        summary = "Create a new department",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Department to create",
            required = true,
            content = @Content(schema = @Schema(implementation = DepartmentDTO.class))
        ),
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Department created",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = DepartmentDTO.class))
            )
        }
    )
    DepartmentDTO createDepartment(@RequestBody DepartmentDTO departmentDTO);

    @PutMapping("/{id}")
    @Operation(
        summary = "Update department by ID",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Department to update",
            required = true,
            content = @Content(schema = @Schema(implementation = DepartmentDTO.class))
        ),
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Department updated",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = DepartmentDTO.class))
            ),
            @ApiResponse(responseCode = "404", description = "Department not found")
        }
    )
    DepartmentDTO updateDepartment(@PathVariable Long id, @RequestBody DepartmentDTO departmentDTO);

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete department by ID",
        responses = {
            @ApiResponse(responseCode = "204", description = "Department deleted"),
            @ApiResponse(responseCode = "404", description = "Department not found")
        }
    )
    void deleteDepartment(@PathVariable Long id);
}

