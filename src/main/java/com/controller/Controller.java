package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Student;
import com.service.StudentService;

@RestController
@RequestMapping(value = "/student")
public class Controller 
{
	@Autowired
	StudentService ss;
	
	@PostMapping(value = "/postall")
	public String postAll(@RequestBody List<Student> s)
	{
		return ss.postAll(s);
	}
	
	@GetMapping(value = "/getall")
	public List<Student> getAll()
	{
		return ss.getAll();
	}
	
	@GetMapping(value = "/getbyid/{id}")
	public Student getById(@PathVariable Integer id)
	{
		return ss.getById(id);
	}
}
