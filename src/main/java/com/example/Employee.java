package com.example;

import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
//@ToString

public class Employee {
    private int empid;
    private String name;
    private int salary;

    public String toString()
    {
        return empid+" of "+name+" has a salary of "+salary;
    }
}



