package in.sp.main.entity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Version;
@Entity
public class Student 
{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String name;
private String email;
private LocalDate dateOfBirth;
private String phoneNumber;
@Version
private Integer version;
public Integer getVersion() {
	return version;
}
public void setVersion(Integer version) {
	this.version = version;
}
@Lob
private byte[] image;
public byte[] getImage() {
	return image;
}
public void setImage(byte[] image) {
	this.image = image;
}
public LocalDate getDateOfBirth() {
	return dateOfBirth;
}
public void setDateOfBirth(LocalDate dateOfBirth) {
	this.dateOfBirth = dateOfBirth;
}
public String getPhoneNumber() {
	return phoneNumber;
}
public void setPhoneNumber(String phoneNumber) {
	this.phoneNumber = phoneNumber;
}
public Long getId() 
{
 return id;
}
public void setId(Long id)
{
 this.id = id;
}
public String getName() 
{
 return name;
}
public void setName(String name) 
{
 this.name = name;
}

public String getEmail() 
{
 return email;
}
public void setEmail(String email) 
{
 this.email = email;
}
@JsonManagedReference
@OneToMany(mappedBy="student", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
private List<Qualification> qualifications;
public void setQualifications(List<Qualification> qualifications) {
    this.qualifications = qualifications;
    if (qualifications != null) {
        qualifications.forEach(q -> q.setStudent(this));
    }
}
public List<Qualification> getQualifications()
{
    return qualifications;
}
@OneToMany(mappedBy="student", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
private List<Address> addresses;
public void setAddresses(List<Address> addresses) {
    this.addresses = addresses;
    if (addresses != null) {
        addresses.forEach(a -> a.setStudent(this));
    }
}
public List<Address> getAddresses() 
{
return addresses;
}
@OneToOne(mappedBy="student", cascade=CascadeType.ALL)
@JsonManagedReference
private FeeDetails fee;

public FeeDetails getFee() {
	return fee;
}
public void setFee(FeeDetails fee) {
	this.fee = fee;
}


}