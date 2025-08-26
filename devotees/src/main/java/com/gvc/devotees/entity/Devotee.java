package com.gvc.devotees.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.util.Date;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Devotee extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @GenericGenerator(name = "native", strategy = "native")
    private Long devoteeId;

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
