package com.example.rediscachingdemo.service;

import com.example.rediscachingdemo.dto.DepartmentDTO;
import com.example.rediscachingdemo.mapper.DepartmentMapper;
import com.example.rediscachingdemo.model.Department;
import com.example.rediscachingdemo.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(dto -> departmentMapper.toDTO(dto))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<DepartmentDTO> getDepartmentById(Long id) {
        return departmentRepository.findById(id).map(dto -> departmentMapper.toDTO(dto));
    }

    @Override
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        Department department = departmentMapper.toEntity(departmentDTO);
        Department saved = departmentRepository.save(department);
        return departmentMapper.toDTO(saved);
    }

    @Override
    public DepartmentDTO updateDepartment(Long id, DepartmentDTO departmentDTO) {
        return departmentRepository.findById(id)
                .map(existing -> {
                    Department updated = departmentMapper.toEntity(departmentDTO);
                    updated.setId(id);
                    Department saved = departmentRepository.save(updated);
                    return departmentMapper.toDTO(saved);
                })
                .orElse(null);
    }

    @Override
    public void deleteDepartment(Long id) {
        if (departmentRepository.existsById(id)) {
            departmentRepository.deleteById(id);
        }
    }
}
