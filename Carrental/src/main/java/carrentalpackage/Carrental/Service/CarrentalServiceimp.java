package carrentalpackage.Carrental.Service;


import carrentalpackage.Carrental.DTO.CarrentalDto;
import carrentalpackage.Carrental.Entity.CarrentalEntity;
import carrentalpackage.Carrental.Respository.CarrentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CarrentalServiceimp implements CarrentalService {
    @Autowired
    private CarrentalRepository carrentalRepository;

    @Override
    public CarrentalEntity AddDatalogic(CarrentalDto carrentalDto){
        //logic 1
//        CarrentalEntity savethedate= new CarrentalEntity(carrentalDto.getCarname()
//                ,carrentalDto.getCarrentalprime(),
//                carrentalDto.getDistance(),
//                carrentalDto.getLocation(),
//                carrentalDto.getSeatsize(),
//                carrentalDto.getConsumername(),
//                carrentalDto.getPhoneno(),
//                carrentalDto.getAcornonac(),
//                carrentalDto.getPerssonalid());
        //logic 2
        CarrentalEntity savethedate= new CarrentalEntity();
        savethedate.setCarname(carrentalDto.getCarname());
        savethedate.setCarrentalprime(carrentalDto.getCarrentalprime());
        savethedate.setDistance(carrentalDto.getDistance());
        savethedate.setLocation(carrentalDto.getLocation());
        savethedate.setSeatsize(carrentalDto.getSeatsize());
        savethedate.setConsumername(carrentalDto.getConsumername());
        savethedate.setPhoneno(carrentalDto.getPhoneno());
        savethedate.setAcornonac(carrentalDto.getAcornonac());
        savethedate.setPerssonalid(carrentalDto.getPerssonalid());
        return  carrentalRepository.save(savethedate);
    }


    @Override
    public List<CarrentalDto> Displaylogic(){
        List<CarrentalEntity> getdatas = carrentalRepository.findAll();// entity collect data
        List<CarrentalDto> transfer= new ArrayList<>();
        for( CarrentalEntity getdata:getdatas){ // => loop =>row
            CarrentalDto set= new CarrentalDto();// assign dto in entity value
            set.setCarname(getdata.getCarname()); // dto(entiry)
            set.setCarrentalprime(getdata.getCarrentalprime());
            set.setDistance(getdata.getDistance());
            set.setLocation(getdata.getLocation());
            set.setSeatsize(getdata.getSeatsize());
            set.setConsumername(getdata.getConsumername());
            set.setPhoneno(getdata.getPhoneno());
            set.setAcornonac(getdata.getAcornonac());
            set.setPerssonalid(getdata.getPerssonalid());
            set.setCarrentalid(getdata.getCarrentalid());
            transfer.add(set);
        }
        return  transfer;

    }

    @Override
    public String Updatecarrental_n_p_cn_no(CarrentalDto carrentalDto){
        Optional<CarrentalEntity> check= carrentalRepository.findByCarrentalid(carrentalDto.getCarrentalid());//2
        if(check.isPresent()){
            CarrentalEntity updatedata=check.get(); // record =>collect
            updatedata.setPhoneno(carrentalDto.getPhoneno());
            updatedata.setCarname(carrentalDto.getCarname());
            updatedata.setConsumername(carrentalDto.getConsumername());
            updatedata.setCarrentalprime(carrentalDto.getCarrentalprime());
            carrentalRepository.save(updatedata);
            return "data updated";
        }else{
            return  "this id "+carrentalDto.getCarrentalid()+" not present in table";
        }
    }

    @Override
    public  String Deletelogic(int carrentalid){
        Optional<CarrentalEntity>  check= carrentalRepository.findByCarrentalid(carrentalid);

        if(check.isPresent()){
            carrentalRepository.deleteByCarrentalid(carrentalid);
            return "this "+carrentalid +" id is deleted";
        }
        else {
            return  "this "+carrentalid+" id is not present in the database";
        }

    }

}
