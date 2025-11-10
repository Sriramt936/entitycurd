package com.example.sri;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@jakarta.persistence.Entity
@Table(name = "mytable")

public class Entity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "No_id")
    private long noId;
    @Column(name="FName")
    private String FName;
    @Column(name="LName")
    private String LName;
    @Column(name="DofB")
    private LocalDate DofB;
    @Column(name="Adderess")
    private String Adderess;


}

