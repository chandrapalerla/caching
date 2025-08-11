package com.hazelcast.mapper;

import com.hazelcast.dto.LocationDTO;
import com.hazelcast.model.Location;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class LocationMapper {
    public LocationDTO toDTO(Location location) {
        if (location == null) return null;
        LocationDTO dto = new LocationDTO();
        BeanUtils.copyProperties(location, dto);
        return dto;
    }

    public Location toEntity(LocationDTO dto) {
        if (dto == null) return null;
        Location location = new Location();
        BeanUtils.copyProperties(dto, location);
        return location;
    }
}
