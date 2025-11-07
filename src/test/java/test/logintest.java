package test;

import org.testng.annotations.Test;
import base.baseclass;
import page.loginpage;

public class logintest extends baseclass {

    @Test
    public void log() throws InterruptedException {
        loginpage obj9 = new loginpage(driver);

        obj9.openLoginPage();

        obj9.input("gayathry300701", "gayathry00101");

        obj9.loginbutton();
    }
}
