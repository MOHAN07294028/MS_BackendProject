package com.techwidhm.springBootApi.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "UserSignUpTable")
public class RegisterEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userUno;
    private int userId;
    private String userFirstName;
    private String userLastName;
    private String userName;
    private String userPassword;
    private String userEmail;
    private String userPhone;
    private String userRole;
    private String userState;
    private final Date enteredOn = new Date();
    private String userGender;
}
