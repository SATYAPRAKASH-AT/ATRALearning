package org.example.Testng;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.*;

public class Lab03 {
    @BeforeSuite

    void demo1() {
        System.out.println("Before suite");

    }
    @BeforeTest
    void demo2(){
        System.out.println("Before test");
    }

    @BeforeClass
    void demo3() {
        System.out.println("Before Class");
    }
    @BeforeMethod
    void demo4(){
        System.out.println("Before method");

}}
