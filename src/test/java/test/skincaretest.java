

package test;

import org.testng.annotations.Test;
import base.baseclass;
import page.skincarepage;

public class skincaretest extends baseclass {
    @Test
    public void addSkincareProductsTest() throws InterruptedException {
        skincarepage skincare = new skincarepage(driver);
        skincare.addAllSkincareProducts();
    }
}

