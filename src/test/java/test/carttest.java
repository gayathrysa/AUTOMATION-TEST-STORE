package test;

import org.testng.annotations.Test;

import base.baseclass;

import page.cartpage;

public class carttest extends baseclass{
	@Test
	public void main() throws InterruptedException {
		
		cartpage obj51 = new cartpage(driver);
		
	
		obj51.start();
		obj51.cartstart();
	
		
	}

}
