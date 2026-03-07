package org.example.Testng;

import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class Lab04 {
    @Description("TC1")
    @Test

    public void Testcase(){
// Two types of Assertion
//        SoftAssert s = new SoftAssert();
//        s.assertEquals("Saty", "Satya", "Not equal");
//        System.out.println("end program");
//        s.assertAll();

        //Hard assertion

        Assert.assertEquals("satya", "Satya");
        System.out.println("end program");

    }
}
