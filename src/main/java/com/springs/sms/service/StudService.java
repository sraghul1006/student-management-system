package com.springs.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.springs.sms.dao.StudDao;
import com.springs.sms.entity.SudentEntity;

@Service
public class StudService {
	
@Autowired
StudDao dao;


	public void addStudentService(SudentEntity student) {
		dao.addStudentDao(student);
	}

	public List<SudentEntity> viewStudentService(){
		return dao.viewStudentDao();
	}
	public void deleteStud(int id) {
		dao.deleteStudDao(id);
	}
	public void updateStud(SudentEntity student) {
		dao.updateStudentDao(student);
	}
}

