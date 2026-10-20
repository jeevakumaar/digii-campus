package com.digicampus.mobility;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {


private final StudentRepository studentRepository;

public StudentController(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
}

@GetMapping
public List<Student> getAllStudents() {
    return studentRepository.findAll();
}

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public Student addStudent(@RequestBody Student student) {
    return studentRepository.save(student);
}

@DeleteMapping("/{id}")
public void deleteStudent(@PathVariable Long id) {
    studentRepository.deleteById(id);
}


}
