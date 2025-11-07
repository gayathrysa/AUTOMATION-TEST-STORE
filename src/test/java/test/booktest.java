package test;

import org.testng.annotations.Test;
import base.baseclass;
import page.bookpage;

public class booktest extends baseclass {

    @Test
    public void addFirstFourBooksToCart() throws InterruptedException {
        bookpage books = new bookpage(driver);
        books.openBooksPage();
        books.clickFirstFourBooksAddToCart();
    }
}
