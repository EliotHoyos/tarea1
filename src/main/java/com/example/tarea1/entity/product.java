package com.example.tarea1.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table(name = "productos")
public class product {
    @Id
    private int id;
    private String nombre;
    private double precio;

}
