package com.klu.democontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	
	@GetMapping("/Student")
	public Student getStudent()
	{
		Student student=new Student();
		
		student.setName("Alex");
		student.setFname("joel");
		student.setAdd("vij");
		
		return student;
	}
	

}
