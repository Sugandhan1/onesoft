package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.StudentDao;
import com.entity.Student;

@Service
public class StudentService 
{
	@Autowired
	StudentDao sd;
	
	public String postAll(List<Student> s) {
		// TODO Auto-generated method stub
		return sd.postAll(s);
	}

	public List<Student> getAll() {
		// TODO Auto-generated method stub
		return sd.getAll();
	}

	public Student getById(Integer id) {
		// TODO Auto-generated method stub
		return sd.getById(id);
	}



}
