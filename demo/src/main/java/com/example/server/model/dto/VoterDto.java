package com.example.server.model.dto;

import com.example.server.model.Region;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class VoterDto {
    private Long id;
    private String fullName;
    private String voterId;     // unique voter ID
    private int age;
    private String gender;
    private Region region;
}