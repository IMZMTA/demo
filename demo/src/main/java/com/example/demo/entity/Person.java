package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
public class Person implements Serializable {
    private Long id;
    private String name;
    private int rank;

    public Person(String name, Long id, int rank) {
        this.name = name;
        this.id = id;
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rank=" + rank +
                '}';
    }
}
