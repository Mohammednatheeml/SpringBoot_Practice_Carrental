package carrentalpackage.Carrental.Service;


import carrentalpackage.Carrental.DTO.CarrentalDto;
import carrentalpackage.Carrental.Entity.CarrentalEntity;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CarrentalService {

    public CarrentalEntity AddDatalogic(CarrentalDto carrentalDto);
    public List<CarrentalDto> Displaylogic();
    public String Updatecarrental_n_p_cn_no(CarrentalDto carrentalDto);
    public  String Deletelogic(int carrentalid);
}
