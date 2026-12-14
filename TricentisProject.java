package TestNGDay3;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TricentisProject {
	
	WebDriver dr;

  @BeforeTest
  public void setUp() {
	  dr = new EdgeDriver();
	  dr.get("https://sampleapp.tricentis.com/101/");
  }
  
  @Test (priority = 1)
  public void VehicleData() {
	WebElement w = dr.findElement(By.xpath("//div[@class='main-navigation']//a[@id='nav_motorcycle']"));
	w.click();
	 
	Select make = new Select(dr.findElement(By.xpath("//select[@id='make']")));
	make.selectByValue("Volkswagen");
	
	Select Model = new Select(dr.findElement(By.xpath("//select[@id='model']")));
	Model.selectByValue("Scooter");
	
	WebElement w1 = dr.findElement(By.xpath("//input[@id='cylindercapacity']"));
	w1.sendKeys("800");
	
	WebElement w2 = dr.findElement(By.xpath("//input[@id='engineperformance']"));
	w2.sendKeys("350");
	
	WebElement w3 = dr.findElement(By.xpath("//input[@id='dateofmanufacture']"));
	w3.sendKeys("10/26/2026");
	
	Select seats = new Select(dr.findElement(By.xpath("//select[@id='numberofseatsmotorcycle']")));
	seats.selectByValue("2");
	
	WebElement w4 = dr.findElement(By.xpath("//input[@id='listprice']"));
	w4.sendKeys("95000");
	
	WebElement w5 = dr.findElement(By.xpath("//input[@id='annualmileage']"));
	w5.sendKeys("500");
	
	WebElement w6 = dr.findElement(By.xpath("//button[@id='nextenterinsurantdata']"));
	w6.click();
	
	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 
  }
  
  @Test (priority = 2)
  public void InsuranceData() {
	WebElement w7 = dr.findElement(By.xpath("//input[@id='firstname']"));
	w7.sendKeys("Atharva");
	
	WebElement w8 = dr.findElement(By.xpath("//input[@id='lastname']"));
	w8.sendKeys("Otari");
	
	WebElement w9 = dr.findElement(By.xpath("//input[@id='birthdate']"));
	w9.sendKeys("03/04/2003");
	
	WebElement w10 = dr.findElement(By.xpath("//label[normalize-space()='Male']//span[@class='ideal-radio']"));
	w10.click();
	
	WebElement w11 = dr.findElement(By.xpath("//input[@id='streetaddress']"));
	w11.sendKeys("Kharadi , Pune");
	
	Select country = new Select(dr.findElement(By.xpath("//select[@id='country']")));
	country.selectByValue("India");
	
	WebElement w12 = dr.findElement(By.xpath("//input[@id='zipcode']"));
	w12.sendKeys("411014");
	
	WebElement w13 = dr.findElement(By.xpath("//input[@id='city']"));
	w13.sendKeys("Pune");
	
	Select occupation = new Select(dr.findElement(By.xpath("//select[@id='occupation']")));
	occupation.selectByValue("Employee");
	
	dr.findElement(By.xpath("//label[normalize-space()='Speeding']//span[@class='ideal-check']")).click();
	
	WebElement w14 = dr.findElement(By.xpath("//input[@id='website']"));
	w14.sendKeys("https://www.linkedin.com/in/atharvaotari874/");
	
	WebElement w15 = dr.findElement(By.xpath("//input[@id='picture']"));
	w15.sendKeys("E:\\atharva document clg\\photo with sign.jpg");
	
	dr.findElement(By.xpath("//button[@id='nextenterproductdata']")).click();
  }
  
  @Test(priority = 3)
  public void ProductData() {
	  
	WebElement w16 = dr.findElement(By.xpath("//input[@id='startdate']"));
	w16.sendKeys("12/14/2026");
	
	Select insurance = new Select(dr.findElement(By.xpath("//select[@id='insurancesum']")));
	insurance.selectByIndex(3);
	
	Select damage = new Select(dr.findElement(By.xpath("//select[@id='damageinsurance']")));
	damage.selectByIndex(1);
	
	dr.findElement(By.xpath("//label[normalize-space()='Euro Protection']//span[@class='ideal-check']")).click();
	dr.findElement(By.xpath("//label[normalize-space()='Legal Defense Insurance']//span[@class='ideal-check']")).click();
	
	WebElement w17 = dr.findElement(By.xpath("//button[@id='nextselectpriceoption']"));
	w17.click();
	
  }	
  
  @Test(priority = 4)
  public void Price() {
	  	  
	  WebElement w18 = dr.findElement(By.xpath("//section[@id='pricePlans']//label[1]//span[1]"));
	  w18.click();
	  
	  WebElement w19 =dr.findElement(By.xpath("//button[@id='nextsendquote']"));
	  w19.click();
	  
  }
  
  @Test(priority = 5)
  public void Quote() {
	  
	  WebElement w20 = dr.findElement(By.xpath("//input[@id='email']"));
	  w20.sendKeys("atharvaotari874@gmail.com");
	  
	  WebElement w21 = dr.findElement(By.xpath("//input[@id='phone']"));
	  w21.sendKeys("1234567895");
	  
	  WebElement w22 = dr.findElement(By.xpath("//input[@id='username']"));
	  w22.sendKeys("atharva");
	  
	  WebElement w23 = dr.findElement(By.xpath("//input[@id='password']"));
	  w23.sendKeys("Atharva@12");
	  
	  WebElement w24 = dr.findElement(By.xpath("//input[@id='confirmpassword']"));
	  w24.sendKeys("Atharva@12");
	  
	  dr.findElement(By.xpath("//textarea[@id='Comments']")).sendKeys("Congrats");
	  
	  dr.findElement(By.xpath("//button[@id='sendemail']")).click();  
  }

  @AfterTest
  public void afterMethod() throws Exception {
	  Thread.sleep(5000);
	  dr.quit();
  }
  
}
