package com.hibernate.main;

import com.hibernate.dto.StudentDTO;
import com.hibernate.service.StudentService;
import com.hibernate.service.impl.StudentServiceImpl;
import com.hibernate.util.InputUtil;


import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    public void run() {
        StudentService studentService = new StudentServiceImpl();
        try (Scanner sc = new Scanner(System.in)) {
            do {
                System.out.println("Welcome to Student Enrollment Data");
                int menuOption = InputUtil.acceptMenuOption(sc);
                switch (menuOption) {
                    case 1:
                        StudentDTO studentDTO = InputUtil.acceptStudentDetailsToSave(sc);
                        studentService.saveStudent(studentDTO);
                        System.out.println("Student has been saved successfully.");
                        break;
                    case 2:
                        String studentId = InputUtil.acceptStudentIdToOperate(sc);
                        studentDTO = studentService.findStudent(studentId);
                        System.out.println("Student has been fetched successfully.");
                        System.out.println(studentDTO);
                        break;
                    case 3:
                        studentId = InputUtil.acceptStudentIdToOperate(sc);
                        String courseName = InputUtil.acceptCourseDetailsToUpdate(sc);
                        studentService.updateCourseDetails(studentId, courseName);
                        System.out.println("course details of student have been updated successfully.");
                        break;
                    case 4:
                        studentId = InputUtil.acceptStudentIdToOperate(sc);
                        studentService.deleteStudent(studentId);
                        System.out.println("Student has been deleted successfully.");
                        break;
                    default:
                        System.out.println("Invalid option entered.");
                }
            } while (InputUtil.wantToContinue(sc));

        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
    }
}