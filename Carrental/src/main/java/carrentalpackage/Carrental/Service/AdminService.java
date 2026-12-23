package carrentalpackage.Carrental.Service;


import carrentalpackage.Carrental.DTO.AdminDto;
import carrentalpackage.Carrental.Entity.AdminEntity;
import carrentalpackage.Carrental.Respository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public String Adminreglogic(AdminDto adminDto){
        AdminEntity savedata = new AdminEntity(adminDto.getAdminid(),adminDto.getRole(),adminDto.getPassword());
        adminRepository.save(savedata);
        return "Admin Register Successfully";
    }

    public List<AdminDto> Displayalllogic() {
        List<AdminEntity> getdataall = adminRepository.findAll();
        List<AdminDto> transfer = new ArrayList<>();
        for (AdminEntity getdata : getdataall) {
            AdminDto adminDto = new AdminDto();
            adminDto.setSerialno(getdata.getSerialno());
            adminDto.setAdminid(getdata.getAdminid());
            adminDto.setRole(getdata.getRole());
            adminDto.setPassword("Not Provided");
            transfer.add(adminDto);
        }
        return transfer;
    }

    public List<AdminDto> Displayparticularlogic(int id) {
        Optional<AdminEntity> getdataall = adminRepository.findById(id);
        List<AdminDto> transfer = new ArrayList<>();
        if(getdataall.isPresent()) {
            AdminEntity adminEntity = getdataall.get();
            AdminDto data = new AdminDto(adminEntity.getSerialno(),adminEntity.getAdminid(),adminEntity.getRole(),"Not Provided");
            transfer.add(data);
        }
        else{
            AdminDto data = new AdminDto(0,"Not get data","Not get data","Not get data");
            transfer.add(data);
        }
        return transfer;
    }

    public List<AdminDto> Displayparticularadminlogic(String adminid) {
        Optional<AdminEntity> getdataall = adminRepository.findByAdminid(adminid);
        List<AdminDto> transfer = new ArrayList<>();
        if(getdataall.isPresent()) {
            AdminEntity adminEntity = getdataall.get();
            AdminDto data = new AdminDto(adminEntity.getSerialno(),adminEntity.getAdminid(),adminEntity.getRole(),"Not Provided");
            transfer.add(data);
        }
        else{
            AdminDto data = new AdminDto(0,"Not get data","Not get data","Not get data");
            transfer.add(data);
        }
        return transfer;
    }

    public boolean Loginlogic(AdminDto adminDto){
        Optional<AdminEntity> check= adminRepository.findByAdminidAndPassword(adminDto.getAdminid(), adminDto.getPassword());

        return   check.isPresent();
    }

}
