package in.sp.main.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import in.sp.main.entity.Address;
import in.sp.main.entity.FeeDetails;
import in.sp.main.entity.Qualification;
import in.sp.main.entity.Student;
import in.sp.main.repository.AddressRepository;
import in.sp.main.repository.FeeRepository;
import in.sp.main.repository.QualificationRepository;
import in.sp.main.service.StudentService;
@RestController
@RequestMapping("/students")
public class StudentController {
@Autowired
StudentService service;
@Autowired
AddressRepository addressRepo;
@Autowired
QualificationRepository qualificationRepo;
@Autowired
FeeRepository feerepo;
// Create Student
@PostMapping
public Student createStudent(@RequestBody Student student){
 return service.saveStudent(student);
}
// upload image
@PostMapping("/{id}/image")
public String uploadImage(@PathVariable Long id,@RequestParam("file") MultipartFile file) throws Exception 
{
    Student student = service.getStudentById(id);
    if(student == null){
        return "Student not found with id : " + id;
    }
    student.setImage(file.getBytes());
    service.saveStudent(student);
    return "Image uploaded successfully";
}
//Get the image
@GetMapping("/{id}/image")
public ResponseEntity<byte[]> getImage(@PathVariable Long id) {

    Student student = service.getStudentById(id);

    if(student.getImage() == null){
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok()
            .contentType(MediaType.IMAGE_JPEG)
            .body(student.getImage());
}
// Get Students with Pagination
@GetMapping
public Page<Student> getAllStudents(Pageable pageable)
{
 return service.getAllStudents(pageable);
}
// Update Student
@PutMapping("/{id}")
public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
 Student existingStudent = service.getStudentById(id);
 existingStudent.setName(student.getName());
 existingStudent.setEmail(student.getEmail());
 existingStudent.setDateOfBirth(student.getDateOfBirth());
 existingStudent.setPhoneNumber(student.getPhoneNumber());
 return service.saveStudent(existingStudent);
}
// update qulification
@PutMapping("/{student_id}/qualification/{id}")
public Qualification updateQualification(@PathVariable Long id, @RequestBody Qualification q){
    Qualification old = qualificationRepo.findById(id).orElse(null);
    old.setDegree(q.getDegree());
    old.setCollege(q.getCollege());
    old.setYear(q.getYear());
    return qualificationRepo.save(old);
}
// Address updation
@PutMapping("/{student_id}/address/{type}")
public Address updateAddressByType( @PathVariable Long student_id,@PathVariable String type,@RequestBody Address newAddress) 
{
    Address address = addressRepo.findByStudentIdAndType(student_id, type);
    address.setStreet(newAddress.getStreet());
    address.setCity(newAddress.getCity());
    address.setState(newAddress.getState());
    address.setPincode(newAddress.getPincode());
    address.setType(newAddress.getType());
    return addressRepo.save(address);
}
// fee update 
@PutMapping("/feeupdate/{student_id}")
public FeeDetails updateFee(@PathVariable Long student_id, @RequestBody FeeDetails newFee) 
{
    Student student = service.getStudentById(student_id);
    if (student == null) 
    {
        throw new RuntimeException("Student not found with id: " + student_id);
    }
    FeeDetails fee = student.getFee();
    if (fee == null)
    {
        fee = new FeeDetails();
        fee.setStudent(student);
    }
    fee.setTotalFee(newFee.getTotalFee());
    fee.setPaidFee(newFee.getPaidFee());
    // DueFee calculate automatically
    double due = fee.getTotalFee() - fee.getPaidFee();
    fee.setDueFee(due);
    student.setFee(fee);
    service.saveStudent(student);
    return fee;
}
// Delete Student
@DeleteMapping("/{id}")
public void deleteStudent(@PathVariable Long id){
 service.deleteStudent(id);
}
}