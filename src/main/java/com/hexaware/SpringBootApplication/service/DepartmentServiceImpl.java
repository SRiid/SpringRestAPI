package com.hexaware.SpringBootApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hexaware.SpringBootApplication.model.Department;
import com.hexaware.SpringBootApplication.model.Student;
import com.hexaware.SpringBootApplication.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService{

	private DepartmentRepository deptRepo;
	
	public DepartmentServiceImpl(DepartmentRepository deptRepo) {
		super();
		this.deptRepo = deptRepo;
	}

	@Override
	public Department createDept(Department dept) {
		// TODO Auto-generated method stub
		return deptRepo.save(dept);
	}

	@Override
	public List<Department> getAllDepartments() {
		// TODO Auto-generated method stub
		return deptRepo.findAll();
	}

	@Override
	public Department getDeptById(int deptId) {
    Optional<Department> departId=deptRepo.findById(deptId);
		
		return departId.get();
	}

	@Override
	public void deleteDeptById(int deptId) {
		// TODO Auto-generated method stub
		deptRepo.deleteById(deptId);
	}

	@Override
	public Department updateDeptById(int deptId, Department dept) {
		// TODO Auto-generated method stub
	    Optional<Department> oldDepart=deptRepo.findById(deptId);
	    if(oldDepart.isPresent()) {
			Department oldDept = oldDepart.get();
			
			oldDept.setDeptId(dept.getDeptId());
			oldDept.setDeptName(dept.getDeptName());
			
			
			return deptRepo.save(oldDept);
		}else {
			throw new RuntimeException("Student with id: "+deptId+" is not found");
		}
	}

}
