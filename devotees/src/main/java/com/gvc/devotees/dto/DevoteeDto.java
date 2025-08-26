package com.gvc.devotees.dto;

import lombok.Data;

import java.util.Date;

@Data
public class DevoteeDto {
    private String fullName;

    private String initiatedName;

    private Date dateOfBirth;

    private String spiritualMaster;

    private String mobileNumber;

    private String address;

    private String city;

    private String state;

    private String area;
}
