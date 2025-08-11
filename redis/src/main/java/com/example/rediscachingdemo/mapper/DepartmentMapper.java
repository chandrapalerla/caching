package com.example.rediscachingdemo.mapper;

import com.example.rediscachingdemo.dto.DepartmentDTO;
import com.example.rediscachingdemo.model.Department;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {
    public DepartmentDTO toDTO(Department department) {
        if (department == null) return null;
        DepartmentDTO dto = new DepartmentDTO();
        BeanUtils.copyProperties(department, dto);
        return dto;
    }

    public Department toEntity(DepartmentDTO dto) {
        if (dto == null) return null;
        Department department = new Department();
        BeanUtils.copyProperties(dto, department);
        return department;
    }
}
