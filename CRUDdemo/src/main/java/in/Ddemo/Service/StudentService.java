package in.Ddemo.Service;

import in.Ddemo.Entity.Student;
import in.Ddemo.Repository.StudentRepository;
import in.Ddemo.dto.CreateStudentRequestDto;
import in.Ddemo.dto.CreateStudentResponseDto;
import in.Ddemo.dto.UpdateStudentResponseDto;
import in.Ddemo.dto.UpdateStudentResquestDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public CreateStudentResponseDto creatstudent(CreateStudentRequestDto studentRequestDto){
        Student student = mapToEntity(studentRequestDto);

        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        Student studentresp = studentRepository.save(student);

        return mapToDto(studentresp);
    }
    public CreateStudentResponseDto getStudent(Long id){
       Optional<Student> studentres= studentRepository.findById(id);
       if (studentres.isPresent()){
           return mapToDto(studentres.get());
       }
       return null;
    }

    public List<CreateStudentResponseDto> getAllStudent(){
        List<Student> studentList= studentRepository.findByDeletedIsFalse();



        return studentList.stream().map(this::mapToDto).toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentResquestDto studentReq){
        Optional<Student> exitstudent=studentRepository.findById(id);

        if (exitstudent.isEmpty()){
            return null;
        }
        Student studentTosave= exitstudent.get();

        studentTosave.setName(studentReq.getName());
        studentTosave.setRollNo(studentReq.getRollNo());
        studentTosave.setSubject(studentReq.getSubject());
        studentTosave.setAge(studentReq.getAge());
        studentTosave.setDeleted(false);

        studentTosave.setUpdatedAt(LocalDateTime.now());

      Student student= studentRepository.save(studentTosave);

      return mapToUpdateDto(student);
    }

    public Boolean delete(Long id){
          Boolean isStudent= studentRepository.existsById(id);
          if (!isStudent) return false;
          studentRepository.deleteById(id);
          return true;
    }

    // exit by id and deleted = false

    public Boolean deletesoft(Long id){
        // get
        // delete= 1
      Optional<Student> exitStudent =   studentRepository.findByIdAndDeletedIsFalse(id);
      if (exitStudent.isEmpty()){
          return false;
      }

      Student studentToSave= exitStudent.get();
      studentToSave.setDeleted(true);
      studentRepository.save(studentToSave);
      return true;
    }


    private Student mapToEntity(CreateStudentRequestDto studentRequestDto){
        Student student=new Student();
        student.setName(studentRequestDto.getName());
        student.setAge(studentRequestDto.getAge());
        student.setEmail(studentRequestDto.getEmail());
        student.setSubject(studentRequestDto.getSubject());
        student.setDeleted(false);

        return student;

    }

    private CreateStudentResponseDto mapToDto(Student student) {
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());

        responseDto.setMessage("Student Save Successfully");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student) {

        UpdateStudentResponseDto responseDto=new UpdateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());

        responseDto.setMessage("Student Save Successfully");
        responseDto.setUpdatedAt(student.getUpdatedAt());
        return responseDto;
    }
}