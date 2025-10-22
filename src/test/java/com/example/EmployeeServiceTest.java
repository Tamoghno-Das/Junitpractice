package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {


    @Test
    // Display the name of the testing method
    @DisplayName("Empty testing of Employee")
    public void getEmpTest() {
        EmployeeService emp = new EmployeeService();
        assertTrue(emp.getEmps().isEmpty());

    }
    @Test
    @DisplayName("Employee By Id")
    // This Annotation is used to run the testing method repeatedly
    //@RepeatedTest(value = 10)
    public void getEmpsTest() {
        EmployeeService emp = new EmployeeService();
        emp.addEmp(new Employee());
        assertThrowsExactly(EmployeeNotFoundException.class,
                ()->emp.getEmpbyId(6),"Employee Not Found");
    }

}