package carrentalpackage.Carrental.Respository;


import carrentalpackage.Carrental.Entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

//This interface is used for useing the query methods
public interface AdminRepository extends JpaRepository<AdminEntity , Integer> {

    Optional<AdminEntity> findByAdminid(String adminid);

    Optional<AdminEntity> findByAdminidAndPassword(String adminid,String password);
}
