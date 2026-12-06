package com.example.demo.service;

import com.example.demo.dto.AddStudentDTO;
import com.example.demo.dto.StudentDto;
import com.example.demo.enitity.Student;
import com.example.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Stream;
@Service
@RequiredArgsConstructor
public class Implimantation implements  StudentService{

    private final StudentRepository studentRepository;
      public List<StudentDto> findAllStudent(){
        List<Student>studentList=studentRepository.findAll();
        List<StudentDto>studentDtos= studentList.stream()
                .map(student->new StudentDto(student.getId(),student.getName(),student.getMail()))
                .toList();
        return studentDtos;
    }

    public StudentDto findOnestudent(Long id){
          Student student=studentRepository.findById(id).orElseThrow();
          StudentDto studentDto=new StudentDto(student.getId(),student.getMail(),student.getName());
          return studentDto;
    }

    public StudentDto addStudent(AddStudentDTO addStudentDTO){
          Student student=new Student();
          student.setName(addStudentDTO.getName());
          student.setMail(addStudentDTO.getMail());
          Student student1=studentRepository.save(student);
          StudentDto studentDto=new StudentDto(student1.getId(),student1.getName(),student1.getMail());
          return studentDto;
    }

    public void deletedata(Long id){
         Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("this id is not found "));
     studentRepository.delete(student);
    }

    public StudentDto Fullupdate(Long id,AddStudentDTO addStudentDTO){
          Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("these student not found please try another id student "));
          student.setName(addStudentDTO.getName());
          student.setMail(addStudentDTO.getMail());
          Student student1=studentRepository.save(student);
          StudentDto studentDto=new StudentDto(student1.getId(),student.getName(),student1.getMail());
          return studentDto;
    }

    public StudentDto updatePatch(Long id,Map<String,Object>update){

          Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("the id in not found "));

          update.forEach((field,value)->{
              switch(field){
                  case "name":
                      student.setName((String)value);
                      break;

                  case "mail":
                      student.setMail((String)value);
                      break;

                  default:
                      throw new IllegalArgumentException("fild in not supported");
              }
          });
          Student student1=studentRepository.save(student);
          StudentDto studentDto=new StudentDto(student1.getId(),student1.getName(),student1.getMail());
          return studentDto;
    }
}
