package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import in.sp.main.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

    Address findByStudentIdAndType(Long student_id, String type);

}