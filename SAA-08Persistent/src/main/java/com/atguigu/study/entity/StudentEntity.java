package com.atguigu.study.entity;

import lombok.Data;

@Data
public class StudentEntity {

    private int id;
    private String name;
    private int age;
    private String email;

    public StudentEntity() {
    }

    public StudentEntity(int id, String name, int age, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
    }
}
