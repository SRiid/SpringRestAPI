package com.hexaware.SpringBootApplication.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.SpringBootApplication.model.Department;
import com.hexaware.SpringBootApplication.model.Student;
import com.hexaware.SpringBootApplication.service.DepartmentService;

@RestController
@RequestMapping("api/department")
public class DepartmentController {
	private DepartmentService deptService;

	public DepartmentController(DepartmentService deptService) {
		super();
		this.deptService = deptService;
	}
	
	@PostMapping
	 public ResponseEntity<Department> CreateDept(@RequestBody Department dept)
	    {
		    
		    Department savedDept=deptService.createDept(dept);
		    return new ResponseEntity<>(savedDept, HttpStatus.CREATED);
	    
	    }

	@GetMapping
	public ResponseEntity<List<Department>> getStudents(){
		List<Department> getDepart=deptService.getAllDepartments();
		return new ResponseEntity<>(getDepart,HttpStatus.OK);
	}


	@GetMapping("{id}")
	public ResponseEntity<Department> getStudentById(@PathVariable ("id") int deptId){
        Department getDeptById=deptService.getDeptById(deptId);
		return new ResponseEntity<>(getDeptById,HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteStudentById(@PathVariable ("id") int deptId){
        deptService.deleteDeptById(deptId);
		return new ResponseEntity<>("record deleted successfully",HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	 public ResponseEntity<Department> updateDept(@PathVariable("id") int deptId,@RequestBody Department dept)
	    {
		    Department updatedDept=deptService.updateDeptById(deptId, dept);
	        return new ResponseEntity<>(updatedDept, HttpStatus.OK);
	    }
}
