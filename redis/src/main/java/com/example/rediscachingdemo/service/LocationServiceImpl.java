package com.example.rediscachingdemo.service;

import com.example.rediscachingdemo.dto.LocationDTO;
import com.example.rediscachingdemo.mapper.LocationMapper;
import com.example.rediscachingdemo.model.Location;
import com.example.rediscachingdemo.repository.LocationRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LocationServiceImpl implements LocationService {
    @Autowired
    private LocationRepository locationRepository;
    @Autowired
    private LocationMapper locationMapper;

    @Override
    public List<LocationDTO> getAllLocations() {
        return locationRepository.findAll().stream()
                .map(location -> locationMapper.toDTO(location))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<LocationDTO> getLocationById(Long id) {
        return locationRepository.findById(id).map(location -> locationMapper.toDTO(location));
    }

    @Override
    public LocationDTO createLocation(LocationDTO locationDTO) {
        Location location = locationMapper.toEntity(locationDTO);
        Location saved = locationRepository.save(location);
        return locationMapper.toDTO(saved);
    }

    @Override
    public LocationDTO updateLocation(Long id, LocationDTO locationDTO) {
        return locationRepository.findById(id)
                .map(existing -> {
                    Location updated = locationMapper.toEntity(locationDTO);
                    updated.setId(id);
                    Location saved = locationRepository.save(updated);
                    return locationMapper.toDTO(saved);
                })
                .orElse(null);
    }

    @Override
    public boolean deleteLocation(Long id) {
        if (locationRepository.existsById(id)) {
            locationRepository.deleteById(id);
            return true;
        }
        return false;
    }
}