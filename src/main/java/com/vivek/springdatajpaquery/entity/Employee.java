package com.vivek.springdatajpaquery.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long empId;
    private String name;
    private Integer age;
    private Boolean active;
    @Column(name = "PHONE_NUMBER")
    private Long phoneNumber = (long) (Math.random() * Math.pow(10, 10));
    private String designation;
    private Double salary = Math.random() * 100000;
}
