package in.Ddemo.Controller;

import in.Ddemo.Entity.Student;
import in.Ddemo.Service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping("/create")
    public String createStudent(@RequestBody Student student){
         Student createStudent=studentService.creatstudent(student);


         return "created";
    }

}
