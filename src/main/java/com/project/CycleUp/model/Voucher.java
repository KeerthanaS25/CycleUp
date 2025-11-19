package com.project.CycleUp.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Voucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private int cost;

    public Voucher() {}

    public Voucher(String name, String description, int cost) {
        this.name = name;
        this.description = description;
        this.cost = cost;
    }


}

