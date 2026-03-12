package rahulsheetyacademy.AbstractComponent;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.OrderPage;

public class AbstractComponent {

	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(css = "[routerlink='/dashboard/myorders']")
	WebElement orderHeader;
	
    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }
    
    public OrderPage goToOrdersPage() {
    	orderHeader.click();    
    	OrderPage orderPage = new OrderPage(driver);
    	return orderPage;
    }
	
	public void waitForElementToAppear(By findBy) {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));
	}		
	
	public void waitForElementToDissAppear(By findBy) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}		
	
	public void waitForWebElementToAppear(WebElement webElement) {
		wait.until(ExpectedConditions.visibilityOf(webElement));
	}
	
}
