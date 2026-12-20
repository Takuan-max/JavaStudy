package raisetech.StudentManagement.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import raisetech.StudentManagement.data.Student;
import raisetech.StudentManagement.data.StudentsCourses;
import raisetech.StudentManagement.service.StudentService;

@RestController
public class StudentController {

  private StudentService Service;

  @Autowired
  public StudentController(StudentService service) {
    Service = service;
  }

  @GetMapping("/student")
  public List<Student> getstudentList(){
    return Service.searchStudentList();
  }

  @GetMapping("/studentsCourses")
  public List<StudentsCourses> getStudentsCourses() {
    return Service.searchStudentCoursesList();
  }

}
