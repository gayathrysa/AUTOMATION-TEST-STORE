package test;



import org.testng.annotations.Test;

import base.baseclass;
import page.haircarepage;

public class haircaretest extends baseclass {
@Test
public void main() {
	haircarepage obj = new haircarepage(driver);
	obj.hair();
	
}
}
