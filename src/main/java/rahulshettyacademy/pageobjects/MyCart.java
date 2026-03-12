package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulsheetyacademy.AbstractComponent.AbstractComponent;

public class MyCart extends AbstractComponent{

	WebDriver driver;
	
	public MyCart(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[text() = 'Checkout']")
	WebElement checkOutButton;
	
	By checkOutButtonBy = By.xpath("//button[text() = 'Checkout']");
	
	
	//Actions Methods
	
	public PaymentMethod clickCheckOutButton() {
		
		waitForElementToAppear(checkOutButtonBy);
		checkOutButton.click();
		
		return new PaymentMethod(driver);
		
		
	}
	
}
