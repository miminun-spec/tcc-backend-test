package com.example.tcc;

import lombok.Data;

import java.util.Date;

@Data
public class ApiError {

    int status;
    String type;
    String message;
    Date timestamp;
}
