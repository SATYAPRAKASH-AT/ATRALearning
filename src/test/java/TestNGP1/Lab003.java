package TestNGP1;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Lab003 {
@Test
    public void SanityRun(){
    System.out.println("Sanity");
    System.out.println("QA");

}
@Test
    public void RegRun(){
    System.out.println("Regression");

}
@Test
    public void  SmokeRun(){
    System.out.println("Smoke");
    Assert.assertTrue(false);
}

}
