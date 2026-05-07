package TestNGP1;

import io.qameta.allure.*;
import io.qameta.allure.AllureId;
import io.qameta.allure.Description;
import io.qameta.allure.Issue;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Lab03 {

    // Grouping of Test Cases
    //  100 ->  20 P0, 30 - P1, 50 - P3
    // 40 - Smoke, 60 Sanity Testcase.

    @Issue("TC123")
    @AllureId("TC#1")
    @Severity(SeverityLevel.NORMAL)
    @Description("Sanity Testcase")
    @Test(groups = {"sanity"},priority = 1)
    public void createBookingPositiveTestcase() {
        System.out.println("Sanity");
        System.out.println("QA");
    }

    @Test(groups = {"sanity"},priority = 2)
    public void RegRun() {
        System.out.println("Reg");
    }

    @Test(groups = {"smoke"},priority = 3)
    public void SmokeRun() {
        System.out.println("Smoke");
        Assert.assertTrue(false);
    }

    @Test(groups = {"qa", "prod"},priority = 3)
    public void QARun() {
        System.out.println("Smoke");
        Assert.assertTrue(false);
    }

    @Test(groups = {"prod"},priority = 3)
    public void ProdRun() {
        System.out.println("Smoke");
        Assert.assertTrue(false);
    }


}