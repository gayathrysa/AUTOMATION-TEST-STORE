package test;

import org.testng.annotations.Test;
import base.baseclass;
import page.fragrancepage;

public class fragrancetest extends baseclass {

    @Test
    public void addAllFragrancesToCart() throws InterruptedException {
        fragrancepage obj5 = new fragrancepage(driver);
        obj5.add();
       obj5.cart();
    }
}
