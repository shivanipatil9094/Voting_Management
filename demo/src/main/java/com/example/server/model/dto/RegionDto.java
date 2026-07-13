package com.example.server.model.dto;

import com.example.server.model.Voter;
import lombok.Data;

import java.util.List;

@Data
public class RegionDto {




        private Long con_id;

        private String name;          // e.g., "Pune Central"
        private String state;         // e.g., "Maharashtra"
        private String code;          // e.g., "PC-01"
        private List<Voter> voters;
    }

