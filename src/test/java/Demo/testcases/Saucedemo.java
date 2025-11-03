package Demo.testcases;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Saucedemo {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
   WebDriver driver = new SafariDriver();
   
   
   
   driver.get("https://www.saucedemo.com");
   driver.findElement(By.id("user-name")).sendKeys("standard_user");
   driver.findElement(By.id("password")).sendKeys("secret_sauce");
   driver.findElement(By.id("login-button")).click();
   
   driver.findElement(By.id("react-burger-menu-btn")).click();
   
   WebElement dropdownFeild  = driver.findElement(By.className("product_sort_container"));
   
   
   Select Select = new Select(dropdownFeild);
   
   Select.selectByVisibleText("Price (low to high)");
   
   //driver.wait(30);
   
   
   
   driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
   
  WebDriverWait Wait = new WebDriverWait(driver,Duration.ofSeconds(3000));
   
   Set mainwindow = driver.getWindowHandles();
   
   driver.findElement(By.id("shopping_cart_container")).click();
   
   driver.findElement(By.id("checkout")).click();
   
   driver.findElement(By.id("first-name")).sendKeys("Rezinkumar");
   
   driver.findElement(By.id("last-name")).sendKeys("Miriyala");
   
   driver.findElement(By.id("postal-code")).sendKeys("500097");
   
   driver.findElement(By.id("continue")).click();
   
   driver.findElement(By.id("finish")).click();
   
   
   
   
	}

}
