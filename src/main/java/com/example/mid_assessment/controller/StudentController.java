package com.example.mid_assessment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mid_assessment.model.Student;
import com.example.mid_assessment.repository.StudentRepository;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentRepository studentRepository;
	
	@GetMapping
	public ResponseEntity<Object> getAllStudent(){
		
		try {
			List<Student> list = studentRepository.findAll();
			
			if(!list.isEmpty()) {
				return ResponseEntity.status(200).body(list);
			}
			
			return ResponseEntity.status(400).body("No Students to show");
		}catch(Exception e) {
			return ResponseEntity.status(402).body("Error while getting students");
		}

	}
	
	@PostMapping("/add")
	public ResponseEntity<Object> addStudent(@RequestBody Student student) {
		
		try {
			Student s1 = studentRepository.findByEmail(student.getEmail()).orElse(null);
			
			if(s1 != null) {
				return ResponseEntity.status(401).body("Student already exists");
			}
			
			return ResponseEntity.status(201).body(studentRepository.save(student));
		}catch(Exception e) {
			return ResponseEntity.status(402).body(e.getMessage());
		}
	}
}
