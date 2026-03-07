package org.example.Testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Lab05 {
    @Test
    public void TestCase1(){
        Assert.assertEquals("True", "True");

    }

    @Test
    public void TestCase2(){
        Assert.assertEquals("False", "True");
    }
}
