package in.Ddemo.Service;

import in.Ddemo.Entity.Student;
import in.Ddemo.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public Student creatstudent(Student studentreq){
        Student student =studentRepository.save(studentreq);
        return student;
    }
    public Student getStudent(Long id){
       Optional<Student> studentres= studentRepository.findById(id);
       if (studentres.isPresent()){
           return studentres.get();
       }
       return null;
    }

    public List<Student> getAllStudent(){
        List<Student> studentList= studentRepository.findAll();
        return studentList;
    }

    public Student updateStudent(Long id,Student studentReq){
        Optional<Student> exitstudent=studentRepository.findById(id);
        if (exitstudent.isEmpty()){
            return null;
        }
        Student studentTosave= exitstudent.get();
        studentTosave.setName(studentReq.getName());
        studentTosave.setRollNo(studentReq.getRollNo());
        studentTosave.setSubject(studentReq.getSubject());
        studentTosave.setEmail(studentReq.getEmail());
        studentTosave.setAge(studentReq.getAge());

       return studentRepository.save(studentTosave);
    }

    public Boolean delete(Long id){
          Boolean isStudent= studentRepository.existsById(id);
          if (!isStudent) return false;
          studentRepository.deleteById(id);
          return true;
    }
}