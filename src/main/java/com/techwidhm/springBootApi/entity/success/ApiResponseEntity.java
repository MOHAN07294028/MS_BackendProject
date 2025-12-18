package com.techwidhm.springBootApi.entity.success;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class ApiResponseEntity {
    private Long intResult;
    private String stringResult;
    private String errorMessage;
}
