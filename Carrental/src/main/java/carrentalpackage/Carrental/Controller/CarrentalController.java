package carrentalpackage.Carrental.Controller;


import carrentalpackage.Carrental.DTO.CarrentalDto;
import carrentalpackage.Carrental.Entity.CarrentalEntity;
import carrentalpackage.Carrental.Service.CarrentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/Car")
public class CarrentalController {
    @Autowired
    private CarrentalService carrentalService;

    @PostMapping("/Add")
    public CarrentalEntity Adddata(@RequestBody CarrentalDto carrentalDto){
        return carrentalService.AddDatalogic(carrentalDto);
    }

    @GetMapping("/getcardata")
    public List<CarrentalDto> Displayallcar(){
        return  carrentalService.Displaylogic();
    }

    @PutMapping("/Updatecardata")
    public String Updatecar(@RequestBody CarrentalDto carrentalDto){
        return carrentalService.Updatecarrental_n_p_cn_no(carrentalDto);

    }

    @DeleteMapping("/delete/{id}")
    public String Deletecar(@PathVariable(name = "id") int carrentalid){
        return carrentalService.Deletelogic(carrentalid);
    }
}
