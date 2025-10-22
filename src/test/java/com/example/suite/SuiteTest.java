package com.example.suite;

/*
    SUITE IS MAINLY USED TO TEST MORE THAN ONE CLASS AT ONCE
    NOT ONLY CLASSES IT IS USED ALSO FOR PACKAGES

 */
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
//@SelectClasses({EmployeeServiceTest.class}) -> this is for classes
@SelectPackages({"com.example.suite"})
public class SuiteTest {
}






