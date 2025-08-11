package com.example.rediscachingdemo.controller;

import com.example.rediscachingdemo.dto.LocationDTO;
import com.example.rediscachingdemo.service.LocationService;
import io.swagger.v3.oas.annotations.Operation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
public class LocationController implements LocationControllerApi {
    private static final Logger logger = LoggerFactory.getLogger(LocationController.class);

    @Autowired
    protected LocationService locationService;

    @GetMapping
    @Operation(summary = "Get all locations")
    public List<LocationDTO> getAllLocations() {
        logger.info("Fetching all locations");
        return locationService.getAllLocations();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get location by ID")
    public LocationDTO getLocationById(@PathVariable Long id) {
        logger.info("Fetching location with id: {}", id);
        return locationService.getLocationById(id).orElse(null);
    }

    @PostMapping
    @Operation(summary = "Create a new location")
    public LocationDTO createLocation(@RequestBody LocationDTO locationDTO) {
        logger.info("Creating location: {}", locationDTO.getCity());
        return locationService.createLocation(locationDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update location by ID")
    public LocationDTO updateLocation(@PathVariable Long id, @RequestBody LocationDTO locationDTO) {
        logger.info("Updating location with id: {}", id);
        return locationService.updateLocation(id, locationDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete location by ID")
    public void deleteLocation(@PathVariable Long id) {
        logger.info("Deleting location with id: {}", id);
        locationService.deleteLocation(id);
    }
}
