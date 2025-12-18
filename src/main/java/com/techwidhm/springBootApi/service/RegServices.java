package com.techwidhm.springBootApi.service;

import com.techwidhm.springBootApi.config.PasswordDecrypt;
import com.techwidhm.springBootApi.entity.LoginEntity;
import com.techwidhm.springBootApi.entity.RegisterEntity;
import com.techwidhm.springBootApi.repository.RegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegServices {

    @Autowired
    RegisterRepository registerRepository;

    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    PasswordDecrypt passwordDecrypt;

    public RegisterEntity registerUser(RegisterEntity userData){
       boolean isUserExists = registerRepository.existsByUserId(userData.getUserId());
       boolean isUserNameExists = registerRepository.existsByUserName(userData.getUserName());

       System.out.println("Register User Exists : " + isUserExists);
       if(isUserExists || isUserNameExists){
           throw new RuntimeException("User Id / User name Already Exists");
       }
       else {
           String hashPassword = passwordEncoder.encode(userData.getUserPassword());
           userData.setUserPassword(hashPassword);
           return registerRepository.save(userData);
       }
    }

    public List<RegisterEntity> getUserDetails() {
        return registerRepository.findAll();
    }

    public boolean checkUserNameExistOrNot(LoginEntity loginEntity) {
       boolean isValid = registerRepository.existsByUserName(loginEntity.getUsername());
       RegisterEntity value = registerRepository.findByUserName(loginEntity.getUsername())
               .orElseThrow(()->new RuntimeException("Username Not Found"));

       boolean isPasswordMatche = passwordDecrypt.checkPassword(loginEntity.getPassword(), value.getUserPassword());
       if(isValid && isPasswordMatche) {
           return isValid && isPasswordMatche;
       }
       else{
           return false;
       }
    }

    public void deleteByUserDetail(Long id) {
        registerRepository.deleteById(id);
    }
}

