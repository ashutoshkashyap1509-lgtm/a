package rahulshettyacademy.tests;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;

public class StandaloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://rahulshettyacademy.com/client/#/dashboard/dash");

		String productName = "ZARA COAT 3";

		driver.findElement(By.id("userEmail")).sendKeys("ashutoshkashyap1509@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Ashu@123");
		driver.findElement(By.id("login")).click();
		
		LandingPage p1 =new LandingPage(driver);
		
		p1.loginApplication("ashutoshkashyap1509@gmail.com", "Ashu@123");

		Thread.sleep(5000);

		List<WebElement> products = driver.findElements(By.cssSelector(".card-body"));

		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		prod.findElement(By.cssSelector(".w-10")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5000));

		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("#toast-container"))));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//button[text() = 'Checkout']")).click();

		driver.findElement(By.cssSelector(".form-group input")).sendKeys("Ind");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

		driver.findElements(By.cssSelector(".ta-results button")).stream()
				.filter(list -> list.getText().equalsIgnoreCase("India")).findFirst().orElse(null).click();

		driver.findElement(By.cssSelector(".action__submit")).click();

	}

}
