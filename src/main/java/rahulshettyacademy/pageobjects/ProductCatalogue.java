package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulsheetyacademy.AbstractComponent.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".card-body")
	List<WebElement> products;
	
	@FindBy(css = "[routerlink*='cart']")
	WebElement loginButton;

	By productBy = By.cssSelector(".card-body");
	By toast = By.cssSelector("#toast-container");
	By spinner = By.cssSelector(".ng-animating");

	// Actions method

	public List<WebElement> getProductList() {
		waitForElementToAppear(productBy);
		return products;
	}

	public WebElement getProductByName(String productName) {
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;
	}
	
	public boolean verifyProductAdded(String productName) {
		Boolean oolean = products.stream().anyMatch(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName));
		return oolean;
	}
	
	public void addToCart(String productName) {
		WebElement prod = getProductByName(productName);
		prod.findElement(By.cssSelector(".w-10")).click();
		waitForElementToAppear(toast);
		waitForElementToDissAppear(spinner);
	}
	
	public MyCart clickCartButton() {
		loginButton.click();
		
		return new MyCart(driver);
	}

}
