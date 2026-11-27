package com.springs.sms;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springs.sms.entity.SudentEntity;

public interface StudentRepo extends JpaRepository<SudentEntity, Integer>{

}
