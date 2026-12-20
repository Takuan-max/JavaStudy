package raisetech.StudentManagement.repository;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import raisetech.StudentManagement.data.Student;
import raisetech.StudentManagement.data.StudentsCourses;

/**
 * 受講生情報を扱うリポジトリ
 *
 * 全件検索や単一検索、コース情報を扱えるクラスです。
 */

@Mapper
public interface StudentRepository {

  /**
   *全件検索します。
   *
   * @return 全件検索した受講生の一覧
   */

  @Select("SELECT * FROM student")
  List<Student> search();

  @Select("SELECT * FROM students_courses")
  List<StudentsCourses> searchStudentsCourses();
}
