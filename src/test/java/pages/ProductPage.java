package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
	WebDriver driver;
	public ProductPage(WebDriver driver) {
		this.driver = driver;
	}
	By addCart = By.id("add-to-cart-sauce-labs-backpack");
	By cart = By.className("shopping_cart_link");
	By checkout = By.id("checkout");
	By firstName = By.id("first-name");
	By lastName = By.id("last-name");
	By postal = By.id("postal-code");
	By contiueBtn = By.id("continue");
	By finishBtn = By.id("finish");
	
	public void addProduct() {
		driver.findElement(addCart).click();
	}
	public void openCart() {
		driver.findElement(cart).click();
	}
	public void checkout() {
		driver.findElement(checkout).click();
	}
	public void enterDetails() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {
			
		}
		driver.findElement(firstName).sendKeys("John");
		driver.findElement(lastName).sendKeys("Doe");
		driver.findElement(postal).sendKeys("591304");

		
	}
	public void continueCheckout() {
		driver.findElement(contiueBtn).click();

	}
	public void finish() {
		driver.findElement(finishBtn).click();

	}
}
