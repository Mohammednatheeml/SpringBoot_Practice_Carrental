package carrentalpackage.Carrental.Controller;


import carrentalpackage.Carrental.DTO.AdminDto;
import carrentalpackage.Carrental.Entity.AdminEntity;
import carrentalpackage.Carrental.Respository.AdminRepository;
import carrentalpackage.Carrental.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/admin")  //This is for MAin URL
public class AdminController {
    @Autowired
    private AdminRepository adminRepository;

    //Request or Response => PostMappping=>insert ,putMapping=>update, GetMapping=Select ,DeleteMapping=Delete

    @GetMapping("/get")
    public String CheckGet(){
        return "Hello World";
    }

    @Autowired
    private AdminService adminService;

    @PostMapping("/reg")
    public String AdminRegister(@RequestBody AdminDto adminDto){
        Optional<AdminEntity> find= adminRepository.findByAdminid(adminDto.getAdminid());
        if(find.isPresent()){
            return "Admin already exist";
        }
        else{
            return adminService.Adminreglogic(adminDto);
        }
    }

    @GetMapping("/Display_admin")
    public List<AdminDto> DisplayAdmin(){
        return adminService.Displayalllogic();
    }

    @GetMapping("/Display_particular/{id}")
    public List<AdminDto> DisplayParticular(@PathVariable(name = "id") int id){
        return adminService.Displayparticularlogic(id);
    }
    @GetMapping("/Display_admin/{adminid}")
    public List<AdminDto> Displayadminid(@PathVariable(name = "adminid") String adminid){
        return adminService.Displayparticularadminlogic(adminid);
    }

    @PostMapping("/login")
    public String LoginApi(@RequestBody AdminDto adminDto){
        boolean result  =adminService.Loginlogic(adminDto);

        if(result){
            return  "login successfully";
        }else{
            return  "login failed";
        }

    }
    }

