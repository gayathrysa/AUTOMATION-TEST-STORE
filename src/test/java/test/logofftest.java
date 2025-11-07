package test;

import org.testng.annotations.Test;

import base.baseclass;
import page.apparelpage;
import page.bookpage;
import page.cartpage;
import page.fragrancepage;
import page.haircarepage;
import page.loginpage;
import page.logoffpage;
import page.makeuppage;
import page.menpage;
import page.skincarepage;

public class logofftest extends baseclass{
	@Test
	public void logoff() throws InterruptedException {
		apparelpage obj2 = new apparelpage(driver);
	     obj2.click();
	     
	     makeuppage obj3= new makeuppage(driver);
			obj3.clicks();
			
		skincarepage skincare = new skincarepage(driver);
		        skincare.addAllSkincareProducts();
		        
		 fragrancepage obj5 = new fragrancepage(driver);
		        obj5.add();
		       obj5.cart();
		       
		 menpage menPage = new menpage(driver);
		       menPage.addtocartmen();
		       
		 haircarepage obj = new haircarepage(driver);
		   	obj.hair();
		   	
		 bookpage books = new bookpage(driver);
	        books.openBooksPage();
	        books.clickFirstFourBooksAddToCart();
	        
	     cartpage obj51 = new cartpage(driver);
			obj51.start();
			obj51.cartstart();
			
			loginpage obj9 = new loginpage(driver);
	        obj9.openLoginPage();
	        obj9.input("gayathry300701", "gayathry00101");
	        obj9.loginbutton();
			
		
	        logoffpage object = new logoffpage(driver);
		        object.logout();
		
	}

}
