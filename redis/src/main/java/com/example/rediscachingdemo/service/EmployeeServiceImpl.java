package com.example.rediscachingdemo.service;

import com.example.rediscachingdemo.dto.EmployeeDTO;
import com.example.rediscachingdemo.mapper.EmployeeMapper;
import com.example.rediscachingdemo.model.Employee;
import com.example.rediscachingdemo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.CacheConfig;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@CacheConfig(cacheNames = "employees")
@Service
public class EmployeeServiceImpl implements EmployeeService {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        logger.info("Fetching all employees");
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = "employees", key = "#id")
    public Optional<EmployeeDTO> getEmployeeById(Long id) {
        logger.info("Fetching employee with id: {} (if not in cache, will query DB)", id);
        Optional<EmployeeDTO> employee = employeeRepository.findById(id).map(employeeMapper::toDTO);
        if (employee.isPresent()) {
            logger.info("Employee with id {} retrieved (may be from cache or DB, see cache logs for details)", id);
        } else {
            logger.warn("Employee with id {} not found", id);
        }
        return employee;
    }

    @Override
    @CachePut(value = "employees", key = "#result.id")
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        logger.info("Creating employee: {}", employeeDTO.getName());
        Employee employee = employeeMapper.toEntity(employeeDTO);
        Employee saved = employeeRepository.save(employee);
        return employeeMapper.toDTO(saved);
    }

    @Override
    @CachePut(value = "employees", key = "#result.id")
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        logger.info("Updating employee with id: {}", id);
        return employeeRepository.findById(id)
                .map(existing -> {
                    Employee updated = employeeMapper.toEntity(employeeDTO);
                    updated.setId(id); // ensure id is set
                    Employee saved = employeeRepository.save(updated);
                    return employeeMapper.toDTO(saved);
                })
                .orElse(null);
    }

    @Override
    @CacheEvict(value = "employees", key = "#id")
    public void deleteEmployee(Long id) {
        logger.info("Deleting employee with id: {}", id);
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        }
    }
}
