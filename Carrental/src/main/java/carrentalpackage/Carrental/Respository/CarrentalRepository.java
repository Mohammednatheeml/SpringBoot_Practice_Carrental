package carrentalpackage.Carrental.Respository;

import carrentalpackage.Carrental.Entity.CarrentalEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface CarrentalRepository extends JpaRepository<CarrentalEntity,Integer> {

    Optional<CarrentalEntity> findByCarrentalid(int carrentalid);


    @Transactional
    void  deleteByCarrentalid(int carrentalid);
}
