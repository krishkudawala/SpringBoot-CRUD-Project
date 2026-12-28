package in.Ddemo.Controller;

import in.Ddemo.Entity.Student;
import in.Ddemo.Service.StudentService;
import in.Ddemo.dto.CreateStudentRequestDto;
import in.Ddemo.dto.CreateStudentResponseDto;
import in.Ddemo.dto.UpdateStudentResponseDto;
import in.Ddemo.dto.UpdateStudentResquestDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<CreateStudentResponseDto> createStudent(
          @Valid @RequestBody CreateStudentRequestDto studentRequestDto){

         CreateStudentResponseDto createStudent=studentService.creatstudent(studentRequestDto);
         return ResponseEntity.status(HttpStatus.CREATED).body(createStudent);
    }

    @GetMapping("/get")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@RequestParam Long id){

        CreateStudentResponseDto studentres=studentService.getStudent(id);

         if (studentres==null){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok(studentres);
    }


    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent(Long id){
         List<CreateStudentResponseDto> studentlist= studentService.getAllStudent();
         if (studentlist.isEmpty()){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok(studentlist);
    }


    @PutMapping("/update")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@RequestParam Long id,
                                                 @RequestBody UpdateStudentResquestDto studentReq
                                                 ){
        UpdateStudentResponseDto student= studentService.updateStudent(id,studentReq);

        if (student==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> delete(@RequestParam Long id){
        Boolean isDeleted =studentService.delete(id);
        if (!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Delete");
    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<String> deleteSoftly(@RequestParam Long id){
        Boolean isDeleted =studentService.deletesoft(id);

        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }
}
