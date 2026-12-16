package in.Ddemo.Service;

import in.Ddemo.Entity.Student;
import in.Ddemo.Repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public Student creatstudent(Student studentreq){
        Student student =studentRepository.creatstudent(studentreq);
        System.out.println("Inside Student Service");
        return student;
    }
}