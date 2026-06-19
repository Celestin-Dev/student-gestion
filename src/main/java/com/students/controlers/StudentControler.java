package com.students.controlers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.students.models.Student;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping(path = "/students", produces = "application/json")
public class StudentControler {

  @GetMapping("/students")
  public List<Student> getStudent() {
    Student student1 = new Student("John Doe", 20);
    Student student2 = new Student("Jane Smith", 22);
    ArrayList<Student> students = new ArrayList<>();
    students.add(student1);
    students.add(student2);
    
      return students;
  }
  
  
}
