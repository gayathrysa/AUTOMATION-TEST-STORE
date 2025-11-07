package test;

import org.testng.annotations.Test;

import base.baseclass;
import page.makeuppage;

public class makeuptest extends baseclass {
	@Test
	public void add()  {
		makeuppage obj3= new makeuppage(driver);
		obj3.clicks();
	}}