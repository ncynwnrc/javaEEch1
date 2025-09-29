package com;

import lombok.Data;

@Data
public class Person {
    private String name;
    private int pid;

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", pid=" + pid +
                '}';
    }
}
