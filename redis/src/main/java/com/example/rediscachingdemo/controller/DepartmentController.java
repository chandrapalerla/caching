package com.example.rediscachingdemo.controller;

import com.example.rediscachingdemo.dto.DepartmentDTO;
import com.example.rediscachingdemo.service.DepartmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController implements DepartmentControllerApi {
    private static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);

    @Autowired
    protected DepartmentService departmentService;

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        logger.info("Fetching all departments");
        return departmentService.getAllDepartments();
    }

    @Override
    public DepartmentDTO getDepartmentById(Long id) {
        logger.info("Fetching department with id: {}", id);
        return departmentService.getDepartmentById(id).orElse(null);
    }

    @Override
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        logger.info("Creating department: {}", departmentDTO.getName());
        return departmentService.createDepartment(departmentDTO);
    }

    @Override
    public DepartmentDTO updateDepartment(Long id, DepartmentDTO departmentDTO) {
        logger.info("Updating department with id: {}", id);
        return departmentService.updateDepartment(id, departmentDTO);
    }

    @Override
    public void deleteDepartment(Long id) {
        logger.info("Deleting department with id: {}", id);
        departmentService.deleteDepartment(id);
    }
}
