package com.klu.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.model.Student;
import com.klu.exception.StudentNotFoundException;
import com.klu.exception.InvalidInputException;

@RestController
@RequestMapping("/student")
public class StudentController
{

	@GetMapping("/{id}")
	public Student getStudent(@PathVariable("id") int id)
	{
	    if(id <= 0)
	    {
	        throw new InvalidInputException("Student ID must be greater than 0");
	    }

	    if(id != 101)
	    {
	        throw new StudentNotFoundException("Student with ID " + id + " not found");
	    }

	    return new Student(101,"Ram Pranai","CSE");
	}

}