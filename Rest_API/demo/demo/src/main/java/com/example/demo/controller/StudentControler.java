package com.example.demo.controller;


import com.example.demo.dto.AddStudentDTO;
import com.example.demo.dto.StudentDto;
import com.example.demo.enitity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class StudentControler {

private final StudentService studentService;

    @GetMapping("/student")
    public List<StudentDto> strundet(){
        List<StudentDto>st=studentService.findAllStudent();

        return st;
    }

    @GetMapping("/student/{id}")
    public StudentDto studentwithId(@PathVariable Long id){
        return studentService.findOnestudent(id);
    }

    @PostMapping("/AddStudent")
    public ResponseEntity<StudentDto> addStudentDTOResponseEntity(@RequestBody AddStudentDTO addStudentDTO){
        return  ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(addStudentDTO));
    }

    @DeleteMapping("/DeleteMaping/{id}")
    public ResponseEntity<Void>DeleteStudentData(@PathVariable Long id){

        studentService.deletedata(id);
        return ResponseEntity.noContent().build();

    }

    @PutMapping("/Putmap/{id}")
    public ResponseEntity<StudentDto> FullUpdate(@PathVariable Long id,@RequestBody AddStudentDTO addStudentDTO){
        StudentDto studentDto=studentService.Fullupdate(id,addStudentDTO);

        return ResponseEntity.ok(studentDto);
    }

    @PatchMapping("/patch/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id , @RequestBody Map<String ,Object>update){
      return ResponseEntity.ok(studentService.updatePatch(id,update));
    }
}
