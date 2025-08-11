package com.example.rediscachingdemo.service;

import com.example.rediscachingdemo.dto.LocationDTO;
import java.util.List;
import java.util.Optional;

public interface LocationService {
    List<LocationDTO> getAllLocations();
    Optional<LocationDTO> getLocationById(Long id);
    LocationDTO createLocation(LocationDTO locationDTO);
    LocationDTO updateLocation(Long id, LocationDTO locationDTO);
    boolean deleteLocation(Long id);
}

