package raisetech.StudentManagement.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import raisetech.StudentManagement.controller.StudentConvertor.StudentConvertor;
import raisetech.StudentManagement.data.Student;
import raisetech.StudentManagement.data.StudentsCourses;
import raisetech.StudentManagement.domain.StudentDetail;
import raisetech.StudentManagement.service.StudentService;

@RestController
public class StudentController {

  private StudentService service;
  private StudentConvertor convertor;

  @Autowired
  public StudentController(StudentService service, StudentConvertor convertor) {
    this.service = service;
    this.convertor = convertor;
  }

  @GetMapping("/student")
  public List<StudentDetail> getstudentList(){
    List<Student> students = service.searchStudentList();
    List<StudentsCourses> studentsCourses = service.searchStudentCoursesList();

    return convertor.convertStudentDetails(students, studentsCourses);
  }

  @GetMapping("/studentsCourses")
  public List<StudentsCourses> getStudentsCourses() {
    return service.searchStudentCoursesList();
  }

}
