package org.example.Testng;

import groovyjarjarantlr4.v4.runtime.Token;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Lab06 {
    //CRUD


    String token;
    Integer BookingId;

    public String getToken(){
        token = "123";
        return token;

    }

    @BeforeTest
    public void getTokenandBookingId(){
        token = getToken();
        BookingId = 1234;
    }

    @Test
    public void testPutReq(){
        System.out.println(token);
        System.out.println(BookingId);

    }

    @Test
    public void testGetReq(){
        System.out.println(token);
        System.out.println(BookingId);

    }
}
