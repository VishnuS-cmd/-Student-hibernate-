package com.hibernate.service.impl;

import com.hibernate.dto.StudentDTO;
import com.hibernate.entity.Student;
import com.hibernate.exception.DuplicationStudentException;
import com.hibernate.exception.StudentNotFoundException;
import com.hibernate.repository.StudentRepository;
import com.hibernate.repository.impl.StudentRepositoryImpl;
import com.hibernate.service.StudentService;
import com.hibernate.util.MapperUtil;

import java.util.Objects;
import java.util.UUID;

public class StudentServiceImpl implements StudentService {


    private final StudentRepository studentRepository;

    public StudentServiceImpl() {
        this.studentRepository = new StudentRepositoryImpl();
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) throws DuplicationStudentException {
//		Owner owner=ownerRepository.findOwner(UUID.fromString(ownerDTO.getId()));
//		if(Objects.nonNull(owner)){
//			throw new DuplicateOwnerException("owner already exists");
//		}
        studentRepository.saveStudent(MapperUtil.convertStudentDtoToEntity(studentDTO));
    }

    @Override
    public StudentDTO findStudent(String studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(UUID.fromString(studentId));
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("student not found");
        }
        return MapperUtil.convertStudentEntityToDto(student);
    }

    @Override
    public void updateCourseDetails(String studentId, String courseName) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(UUID.fromString(studentId));
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("student not found");
        }
        studentRepository.updateCourseDetails(UUID.fromString(studentId), courseName);
    }

    @Override
    public void deleteStudent(String studentId) throws StudentNotFoundException {

        Student student = studentRepository.findStudent(UUID.fromString(studentId));
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("student not found");
        }
        studentRepository.deleteStudent(UUID.fromString(studentId));
    }
}