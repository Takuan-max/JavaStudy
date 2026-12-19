package raisetech.StudentManagement;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentsCourses {

  private int id;
  private String name;
  private int student_id;
  private LocalDateTime daytStart;
  private LocalDateTime daytFinish;

}
