package com.springs.sms.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.springs.sms.StudentRepo;
import com.springs.sms.entity.SudentEntity;

@Component
public class StudDao {
@Autowired
StudentRepo repo;
	public void addStudentDao(SudentEntity student) {
		repo.save(student);
		
	}
	
	public List<SudentEntity> viewStudentDao(){
		return repo.findAll();
	}
	
	public void deleteStudDao(int id) {
		repo.deleteById(id);
	}
	public void updateStudentDao(SudentEntity student) {
		repo.save(student);
	}
}
