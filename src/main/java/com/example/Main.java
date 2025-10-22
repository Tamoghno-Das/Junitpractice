package com.example;

import java.util.List;

public class Main {
    static void main() {
        EmployeeService service = new EmployeeService();
        service.addEmp(new Employee(1,"John",10000));
        service.addEmp(new Employee(2,"Jane",20000));
        service.addEmp(new Employee(3,"Jacob",30000));
        service.addEmp(new Employee(4,"Jamie",40000));
        service.addEmp(new Employee(5,"Johnson",50000));
        service.addEmp(new Employee(6,"Jacob",60000));



    }
}
