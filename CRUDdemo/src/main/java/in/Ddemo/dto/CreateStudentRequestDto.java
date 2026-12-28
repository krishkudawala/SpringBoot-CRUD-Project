package in.Ddemo.dto;

import jakarta.validation.constraints.*;
import org.jspecify.annotations.NonNull;

public class CreateStudentRequestDto {

    @NotBlank(message = "Name Cannot be null/Empty or Blank")
    @Size(min = 2,max = 50)
    private String name;


    @NotNull(message = "Student be alteast 18 year old")
    @Min(value = 18)
    private int age;


    @NotBlank(message = "Must fill !!")
    @Email(message = "Student must be valid")
    private String email;

    @NonNull
    private Integer RollNo;

    @NotBlank
    private String subject;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return RollNo;
    }

    public void setRollNo(int rollNo) {
        RollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }


}
