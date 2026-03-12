package rahulshettyacademy.tests;



import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidation extends BaseTest {
	
	String productName = "ZARA COAT 3";
	
	@Test
	public void LoginErrorValidation1() {
	//String productName = "ZARA COAT 3";
	landingPage.loginApplication("ashutoshkashyap1509@gmail.com", "Ashu@123");
	System.out.println(landingPage.getErrorMessage());
	}
	
	@Test
	public void ProductErrorValidation() {
		ProductCatalogue productCatalogue = landingPage.loginApplication("ashutoshkashyap1509@gmail.com", "Ashu@123");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.getProductByName(productName);
		productCatalogue.addToCart(productName);
		productCatalogue.clickCartButton();
		Boolean oolean  = productCatalogue.verifyProductAdded(productName);
		System.out.println(oolean);
		Assert.assertEquals(true, oolean);
		
		
	}

}
