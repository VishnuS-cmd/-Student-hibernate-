package com.hibernate.service;


import com.hibernate.dto.StudentDTO;
import com.hibernate.exception.DuplicationStudentException;
import com.hibernate.exception.StudentNotFoundException;

public interface StudentService {
    void saveStudent(StudentDTO studentDTO) throws DuplicationStudentException;

    StudentDTO findStudent(String studentId) throws StudentNotFoundException;

    void updateCourseDetails(String ownerId, String courseName) throws StudentNotFoundException;

    void deleteStudent(String studentId) throws StudentNotFoundException;

}