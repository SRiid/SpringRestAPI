package com.hexaware.SpringBootApplication.service;

import java.util.List;

import com.hexaware.SpringBootApplication.model.Department;

public interface DepartmentService {

	Department createDept(Department dept);
	
	List<Department> getAllDepartments();
	
	Department getDeptById(int deptId);
	
	void deleteDeptById(int deptId);
	
	Department updateDeptById(int deptId, Department dept);
 }
