package ch8_5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBoxesTest {
	protected WebDriver driver;
	private WebElement checkBoxE;
	
	private static String baseUrl = "https://www.ironspider.ca/forms/checkradio.htm";
	private By checkBoxBy = By.xpath(".//input[@type='checkbox' and @value='red']");
	
	@BeforeTest
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		System.out.println("The browser has been opened");
	}
	
	@Test (priority = 1)
	public void findCheckBoxElement() {
		checkBoxE = driver.findElement(checkBoxBy);
		System.out.println("Red Checkbox found!");
	}
	
	@Test (priority = 2)
	public void checkBox() {
		if(!checkBoxE.isSelected()) {
			checkBoxE.click();
		}
		Assert.assertTrue(checkBoxE.isSelected(),"Check Box should be selected! - Error");
		System.out.println("Checkbox checked correctly!");
	}
	
	@Test (priority = 3)
	public void unCheckBox() {
		checkBoxE.click();
		Assert.assertTrue(!checkBoxE.isSelected(),"Check Box shouldn't be selected! - Error");
		System.out.println("Checkbox unchecked correctly!");
	}
	
	@AfterTest
	public void tearDown() {
		System.out.println("The browser has been closed!");
		if(driver!=null) {
			driver.quit();
		}
	}
}
