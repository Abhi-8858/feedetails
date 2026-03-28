package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.FeeDetails; 
@Repository
public interface FeeRepository extends JpaRepository<FeeDetails, Long> {

}