package com.vivek.springdatajpaquery.entity;

import lombok.Builder;
import lombok.ToString;

@Builder
@ToString
public class User {
    private final String name;   // required
    private final int age;       // optional
    private final String address;
    private final String phone;

}
