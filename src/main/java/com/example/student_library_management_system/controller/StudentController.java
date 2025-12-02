package com.example.student_library_management_system.controller;

import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.requestdto.StudentRequestDto;
import com.example.student_library_management_system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student/apis")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/save")
    public String saveStudent(@RequestBody StudentRequestDto studentRequestDto){
        String response = studentService.addStudent(studentRequestDto);
        return response;
    }

    @GetMapping("/findById/{id}")
    public Object findStudentById(@PathVariable int id){
        try {
            Student student = studentService.findStudentById(id);
            return student;
        } catch (Exception e){
            System.out.println("Exception occurred : "+e.getMessage());
            return "Exception occurred : "+e.getMessage();
        }
    }

    @GetMapping("/findBypage")
    public List<Student> findAllByPage(@RequestParam int pageNo, @RequestParam int pageSize){
        List<Student> studentList = studentService.findAllPage(pageNo, pageSize);
        return studentList;
    }

    @GetMapping("/findAll")
    public List<Student> findAll(){
        List<Student> studentList = studentService.findAll();
        return studentList;
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable int id){
        String response = studentService.deleteById(id);
        return response;
    }

    @PutMapping("/update/{id}")
    public String updateStudentPut(@PathVariable int id, @RequestBody StudentRequestDto studentRequestDto){
        String respnse = studentService.updateStudentPut(id, studentRequestDto);
        return respnse;
    }

    @GetMapping("/findByEmail")
    public Student getStudentByEmail(@RequestParam String email){
        Student student = studentService.findStudentByEmail(email);
        return student;
    }

    @GetMapping("/findByDept")
    public List<Student> getStudentByDept(@RequestParam String dept){
        List<Student> studentList = studentService.findStudentByDept(dept);
        return studentList;
    }
}
