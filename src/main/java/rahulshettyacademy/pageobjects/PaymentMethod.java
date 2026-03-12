package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulsheetyacademy.AbstractComponent.AbstractComponent;

public class PaymentMethod extends AbstractComponent{

	WebDriver driver;
	
	public PaymentMethod(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	@FindBy(css = ".form-group input")
	WebElement country;
	
	@FindBy(css = ".ta-results button")
	List<WebElement> countryList;
	
	@FindBy(css = ".action__submit")
	WebElement submitButton;
	
	
	By dynamicDropdown = By.cssSelector(".ta-results");
	
	//Actions Methods
	public void selectTheCountry(String Region) {
		country.sendKeys(Region);
		waitForElementToAppear(dynamicDropdown);
		countryList.stream().filter(list -> list.getText().equalsIgnoreCase("India")).findFirst().orElse(null).click();	
		submitButton.click();
	}
	
	public void getCountryList() {
		
	}
	
}
