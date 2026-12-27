package raisetech.StudentManagement.data;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Student {

  private int id;
  private String fullName;
  private String kanaName;
  private String nickname;
  private int age;
  private String email;
  private String address;
  private String gender;
  private String remark;
  private boolean isDeleted;
}
