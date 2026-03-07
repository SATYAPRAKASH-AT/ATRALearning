package org.example.Testng;

import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class Lab02 {
    @Description("Verify the first test case")
    @Test
    public void getrequest(){
        System.out.println("TC");
    }
    @Description("Verify the second test case")
    @Test
    public void getrequest2(){
        System.out.println("TC2");
}
@Description("Verify the third test case")
@Test
    public void getrequest3(){
        System.out.println("TC3");
    }
}
