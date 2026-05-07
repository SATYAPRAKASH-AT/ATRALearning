package TestNGP1;

import org.testng.annotations.Test;

public class Lab04 {
    @Test(groups = {"Sanity"})
    public void Sanityset(){
        System.out.println("Sanity Cases");
    }
    @Test(groups = {"Reg"})
    public void Regtest(){
        System.out.println("Regression suite");
    }

}
