package com.example.rediscachingdemo.mapper;

import com.example.rediscachingdemo.dto.EmployeeDTO;
import com.example.rediscachingdemo.dto.DepartmentDTO;
import com.example.rediscachingdemo.dto.LocationDTO;
import com.example.rediscachingdemo.model.Employee;
import com.example.rediscachingdemo.model.Department;
import com.example.rediscachingdemo.model.Location;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    public EmployeeDTO toDTO(Employee employee) {
        if (employee == null) return null;
        EmployeeDTO dto = new EmployeeDTO();
        BeanUtils.copyProperties(employee, dto);
        if (employee.getDepartment() != null) {
            DepartmentDTO deptDTO = new DepartmentDTO();
            BeanUtils.copyProperties(employee.getDepartment(), deptDTO);
            dto.setDepartment(deptDTO);
        }
        if (employee.getLocation() != null) {
            LocationDTO locDTO = new LocationDTO();
            BeanUtils.copyProperties(employee.getLocation(), locDTO);
            dto.setLocation(locDTO);
        }
        return dto;
    }

    public Employee toEntity(EmployeeDTO dto) {
        if (dto == null) return null;
        Employee employee = new Employee();
        BeanUtils.copyProperties(dto, employee);
        if (dto.getDepartment() != null) {
            Department dept = new Department();
            BeanUtils.copyProperties(dto.getDepartment(), dept);
            employee.setDepartment(dept);
        }
        if (dto.getLocation() != null) {
            Location loc = new Location();
            BeanUtils.copyProperties(dto.getLocation(), loc);
            employee.setLocation(loc);
        }
        return employee;
    }
}
