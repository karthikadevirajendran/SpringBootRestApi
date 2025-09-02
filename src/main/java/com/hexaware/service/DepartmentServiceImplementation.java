package com.hexaware.service;

import com.hexaware.entity.Department;
import com.hexaware.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImplementation implements DepartmentService {

    private DepartmentRepository departmentRepo;

    public DepartmentServiceImplementation(DepartmentRepository departmentRepo) {
        this.departmentRepo = departmentRepo;
    }

    @Override
    public Department createDepartment(Department dept) {
        return departmentRepo.save(dept);
    }
}