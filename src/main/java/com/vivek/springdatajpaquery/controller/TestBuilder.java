package com.vivek.springdatajpaquery.controller;

import com.vivek.springdatajpaquery.entity.User;

public class TestBuilder {
    public static void main(String[] args) {
        User user = User.builder()
                .name("vivek")
                .age(34)
                .address("kolkata")
                .phone("123456").build();
        System.out.println(user);
    }
}
