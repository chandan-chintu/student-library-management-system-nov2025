package com.example.student_library_management_system.repository;

import com.example.student_library_management_system.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    //writing custom user defined queries

    @Query(nativeQuery = true, value = "select * from student where email = :inputEmail")
    public Student findStudentByEmail(String inputEmail);

    @Query(nativeQuery = true, value = "select * from student where dept = :inputDept")
    public List<Student> findStudentByDept(String inputDept);

    @Query(nativeQuery = true, value = "select * from student where dept = :inputDept and sem = :inputSem")
    public List<Student> findStudentByDeptAndSem(String inputDept, String inputSem);

    @Query(nativeQuery = true, value = "select * from student where dept = :inputDept or sem = :inputSem")
    public List<Student> findStudentByDeptOrSem(String inputDept, String inputSem);

    @Query(nativeQuery = true, value = "select * from student where email like %:inputEmail%")
    public Student findStudentByEmailMatch(String inputEmail);
}
