package StepDefination;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.MyCart;
import rahulshettyacademy.pageobjects.PaymentMethod;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderStepDefination extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	
	@Given("I landed on E-Commerce page.")
	public void I_landed_on_ECommerce_page() throws IOException {
		landingPage = LaunchBrowser();
	}
	
	@Given("^Logged into E-Commerce Website with username (.+) and password (.+)$")
	public void logged_into_ecommerce_website_with_username_and_password(String userName, String password) {
		productCatalogue = landingPage.loginApplication(userName, password);
	}
	
	@When("^I add the product (.+) to Cart$") 
	public void i_add_the_product_to_cart(String productName) {
		List<WebElement> products = productCatalogue.getProductList();
		System.out.println(products);
		productCatalogue.addToCart(productName);
	}
	
	@When("^Checkout the product name (.+) and Submit the order$")
	public void checkout_the_product_name_and_submit_the_order(String productName) {
		MyCart myCart = productCatalogue.clickCartButton();
		PaymentMethod pay = myCart.clickCheckOutButton();
		pay.selectTheCountry("Ind");
	}
	
	
}
