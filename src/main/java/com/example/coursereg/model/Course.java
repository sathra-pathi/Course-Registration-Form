package com.example.coursereg.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Course {
    @Id
    private int cid;
    private String courseame;
    private String trainer;
    private int amount;




}
