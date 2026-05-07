package TestNGP1;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Lab08 {

    @Parameters("browser")
    @Test  (priority = 1)                  // ← better practice for browser setup
    public void setup(String value) {
        System.out.println("Browser is " + value);

        switch (value) {
            case "firefox":
                System.out.println("Firefox starting and Running TC");
                break;
            case "chrome":
                System.out.println("Chrome starting and Running TC");
                break;
            case "edge":           // ← added edge case
                System.out.println("Edge starting and Running TC");
                break;
            default:
                System.out.println("No idea WHAT TO START");
        }

    }}