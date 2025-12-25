package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.Student;
import com.repository.StudentRepository;

@Repository
public class StudentDao 
{
	@Autowired
	StudentRepository sr;
	
	public String postAll(List<Student> s) {
		// TODO Auto-generated method stub
		sr.saveAll(s);
		return "Saved successfully";
	}

	public List<Student> getAll() {
		// TODO Auto-generated method stub
		return sr.findAll();
	}

	public Student getById(Integer id) {
		// TODO Auto-generated method stub
		return sr.findById(id).get();
	}


}
