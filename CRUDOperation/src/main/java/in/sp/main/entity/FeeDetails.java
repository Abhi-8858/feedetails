package in.sp.main.entity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
@Entity
public class FeeDetails 
{
	@Id
	    private Long studentId;
	    public Long getStudentId()
	    {
	       return studentId;
        }
public void setStudentId(Long studentId) {
	this.studentId = studentId;
}
		private Double totalFee;
	    private Double paidFee;
	    private Double dueFee;
	    @OneToOne
	    @MapsId
	    @JsonBackReference
	    @JoinColumn(name = "student_id")
	    private Student student;
		
		public Double getTotalFee() {
			return totalFee;
		}
		public void setTotalFee(Double totalFee) {
			this.totalFee = totalFee;
		}
		public Double getPaidFee() {
			return paidFee;
		}
		public void setPaidFee(Double paidFee) {
			this.paidFee = paidFee;
		}
		public Double getDueFee() {
			return dueFee;
		}
		public void setDueFee(Double dueFee) {
			this.dueFee = dueFee;
		}
		public Student getStudent() {
			return student;
		}
		public void setStudent(Student student) 
		{
			this.student = student;
		}    
	    
}
