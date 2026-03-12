package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.Browser;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.MyCart;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.PaymentMethod;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrdertest extends BaseTest {
	
	String productName = "ZARA COAT 3";
	
	
	@Test(dataProvider="getData")
	public void submitOrder(HashMap<String,String> data) throws IOException {
		// TODO Auto-generated method stub

		LandingPage landingPage = LaunchBrowser();
		ProductCatalogue productCatalogue = landingPage.loginApplication("ashutoshkashyap1509@gmail.com", "Ashu@123");
		List<WebElement> products = productCatalogue.getProductList();
		System.out.println(products);
		productCatalogue.addToCart(productName);
		MyCart myCart = productCatalogue.clickCartButton();
		PaymentMethod pay = myCart.clickCheckOutButton();
		pay.selectTheCountry("Ind");
	}
	
	@Test(dependsOnMethods = {"submitOrder"})
	public void viewOrderHistory() throws InterruptedException {
		ProductCatalogue productCatalogue = landingPage.loginApplication("ashutoshkashyap1509@gmail.com", "Ashu@123");
		//productCatalogue.waitForWebElementToAppear(driver.findElement(By.cssSelector("*[routerlink='/dashboard/myorders']")));
		System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
		Thread.sleep(5000);
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.verifyProductAdded(productName));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {

	    List<HashMap<String,String>> data =
	            getJSONDataToMap(System.getProperty("user.dir")
	            + "\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");

	    return new Object[][] {{data.get(0)}, {data.get(1)}};
	}
}
