package com.springs.sms.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springs.sms.StudentRepo;
import com.springs.sms.entity.SudentEntity;
import com.springs.sms.service.StudService;

@RestController
public class StuController {
	
@Autowired
StudService service;

@PostMapping("/addnewStud")
	public void addStudent(@RequestBody SudentEntity student) {
	service.addStudentService(student);
}

	@GetMapping("/viewStud")
	 public List<SudentEntity> viewStudents() {
        return service.viewStudentService();
    }
	
	@DeleteMapping("/DeleteStud/{id}")
	public void deleteStud(@PathVariable int id) {
		service.deleteStud(id);
	}
	@PutMapping("/updateStud")
	public void updateStud(@RequestBody SudentEntity student) {
		service.updateStud(student);
	}
	
}
