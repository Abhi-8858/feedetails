package in.sp.main.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import in.sp.main.entity.Student;
import in.sp.main.entity.FeeDetails;
import in.sp.main.repository.StudentRepository;
@Service
public class StudentService
{
@Autowired
StudentRepository repo;
// Save Student
//public Student saveStudent(Student student)
//{
// return repo.save(student);
//}
public Student saveStudent(Student student) {
    FeeDetails fee = student.getFee();
    if (fee != null) {
        double dueFee = fee.getTotalFee() - fee.getPaidFee();
        fee.setDueFee(dueFee);  // automatically calculate
        fee.setStudent(student);
        if (dueFee > 0) {
            System.out.println("Student Name : " + student.getName() + " due fee : " + dueFee);
        }
    }
    return repo.save(student);
}
// Get All Students
public List<Student> getAllStudents()
{
 return repo.findAll();
}
// Pagination
public Page<Student> getAllStudents( Pageable pageable)
{ 
 return repo.findAll(pageable);
}
// Get Student by ID
public Student getStudentById(Long id){
 return repo.findById(id).orElse(null);
}
// Delete Student
public void deleteStudent(Long id)
{
 repo.deleteById(id);
}

}