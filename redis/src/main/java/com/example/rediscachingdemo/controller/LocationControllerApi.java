package com.example.rediscachingdemo.controller;

import com.example.rediscachingdemo.dto.LocationDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;

public interface LocationControllerApi {
    @GetMapping
    @Operation(
        summary = "Get all locations",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "List of locations",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = LocationDTO.class))
            )
        }
    )
    List<LocationDTO> getAllLocations();

    @GetMapping("/{id}")
    @Operation(
        summary = "Get location by ID",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Location found",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = LocationDTO.class))
            ),
            @ApiResponse(responseCode = "404", description = "Location not found")
        }
    )
    LocationDTO getLocationById(@Parameter(description = "Location ID") @PathVariable Long id);

    @PostMapping
    @Operation(
        summary = "Create a new location",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Location to create",
            required = true,
            content = @Content(schema = @Schema(implementation = LocationDTO.class))
        ),
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Location created",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = LocationDTO.class))
            )
        }
    )
    LocationDTO createLocation(@RequestBody LocationDTO locationDTO);

    @PutMapping("/{id}")
    @Operation(
        summary = "Update location by ID",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Location to update",
            required = true,
            content = @Content(schema = @Schema(implementation = LocationDTO.class))
        ),
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Location updated",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = LocationDTO.class))
            ),
            @ApiResponse(responseCode = "404", description = "Location not found")
        }
    )
    LocationDTO updateLocation(@PathVariable Long id, @RequestBody LocationDTO locationDTO);

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete location by ID",
        responses = {
            @ApiResponse(responseCode = "204", description = "Location deleted"),
            @ApiResponse(responseCode = "404", description = "Location not found")
        }
    )
    void deleteLocation(@PathVariable Long id);
}

