package com.techwidhm.springBootApi.controller;

import com.techwidhm.springBootApi.entity.LoginEntity;
import com.techwidhm.springBootApi.entity.RegisterEntity;
import com.techwidhm.springBootApi.entity.success.ApiResponseEntity;
import com.techwidhm.springBootApi.service.RegServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins =  "https://ms-frontend-project.vercel.app/")
public class RegisterController {

    @Autowired
    private RegServices regServices;

    // Sign-up User Details
    @PostMapping("/register")
    public ApiResponseEntity userRegister(
            @RequestBody RegisterEntity registerEntity) {
        ApiResponseEntity response = new ApiResponseEntity();
        if(registerEntity.getUserId() > 0){
            try {
                RegisterEntity result =
                        regServices.registerUser(registerEntity);

                response.setIntResult(result.getUserUno());
                response.setStringResult("success");
                response.setErrorMessage("");

            } catch (Exception e) {
                response.setIntResult(0L);
                response.setStringResult("");
                response.setErrorMessage(e.getMessage());
            }
        }
        else {
            response.setIntResult(0L);
            response.setStringResult("");
            response.setErrorMessage("User Id is required");
        }

        return response;
    }

    // Get User Data's
    @GetMapping("/getUserDetaisl")
    public List<RegisterEntity> getUserDetaisl(){
       return regServices.getUserDetails();
    }

    @PostMapping("/deleteUserData")
    public ApiResponseEntity deleteUserData(@RequestParam @RequestBody Map<String, Long> payload) {
        Long id = payload.get("id");
        ApiResponseEntity response = new ApiResponseEntity();
        try {
            regServices.deleteByUserDetail(id);
            long randomValue = (long) (Math.random() * 1000L);
            response.setIntResult(randomValue);
            response.setStringResult("Deleted Successfully");
            response.setErrorMessage("");
        } catch (Exception e) {
            response.setIntResult(0L);
            response.setStringResult("");
            response.setErrorMessage("Operation Unsuccessful");
        }
        return response;

    }

    // Login Method
    @PostMapping("/login")
    public ApiResponseEntity loginUser(@RequestBody LoginEntity loginEntity) {
       boolean isResult = regServices.checkUserNameExistOrNot(loginEntity);
      ApiResponseEntity response = new ApiResponseEntity();
        if(isResult){
            long randomValue = (long) (Math.random() * 1000L);
            response.setIntResult(randomValue);
            response.setStringResult("Login Success");
            response.setErrorMessage("");
        }
        else{
            response.setIntResult(0L);
            response.setStringResult("");
            response.setErrorMessage("Username or password is incorrect");
        }
        return response;
    }
}

