package com.example.server.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Setter
@Getter

@Entity
public class Region
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long con_id;

    private String name;          // e.g., "Pune Central"
    private String state;         // e.g., "Maharashtra"
    private String code;          // e.g., "PC-01"

    @OneToMany(mappedBy = "constituency")
    private List<Voter> voters;
}