package raisetech.StudentManagement.data;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentsCourses {

  private int id;
  private String name;
  private int studentID;
  private LocalDateTime dayStart;
  private LocalDateTime dayFinish;

}
