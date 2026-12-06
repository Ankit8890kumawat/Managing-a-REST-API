package com.example.demo.service;

import com.example.demo.dto.AddStudentDTO;
import com.example.demo.dto.StudentDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;
@Service
public interface StudentService {
    List<StudentDto>findAllStudent();
    StudentDto findOnestudent(Long id);

    StudentDto addStudent(AddStudentDTO addStudentDTO);

    void deletedata(Long id);

    StudentDto Fullupdate(Long id,AddStudentDTO addStudentDTO);

    StudentDto updatePatch(Long id,Map<String, Object>update);

}
