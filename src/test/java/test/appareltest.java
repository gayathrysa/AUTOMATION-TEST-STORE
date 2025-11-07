package test;



import org.testng.annotations.Test;

import base.baseclass;
import page.apparelpage;

public class appareltest extends baseclass{
	
	@Test
	public void apparel() throws InterruptedException
	{
		apparelpage obj2 = new apparelpage(driver);
	     obj2.click();
		
	}

}


