package com.example;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {
    List<Employee> emps = new ArrayList<Employee>();

    public List<Employee> getEmps() {
        IO.println("There are some employees available in the system");
        return emps;
    }
    public void addEmp(Employee e)
    {
        emps.add(e);
    }
    public void getEmpbyId(int id) throws EmployeeNotFoundException
    {
        emps.stream().filter((e)->e.getEmpid()==id)
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found"));
    }
}
