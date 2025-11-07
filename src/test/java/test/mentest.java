package test;

import org.testng.annotations.Test;
import base.baseclass;

import page.menpage;

public class mentest extends baseclass {

    @Test
    public void addFirstTwoMenProductsTest() throws InterruptedException {
       
       menpage menPage = new menpage(driver);
       menPage.addtocartmen();

      
    }
}
