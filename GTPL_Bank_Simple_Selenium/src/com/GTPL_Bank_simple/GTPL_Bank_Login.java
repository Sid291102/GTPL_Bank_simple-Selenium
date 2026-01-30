package com.GTPL_Bank_simple;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;

public class GTPL_Bank_Login {

	public static void main(String[] args)throws Exception {
		
		//Launching Chrome Browser
		WebDriver driver =new ChromeDriver();
		
		//Maximize Chrome Browser window
		driver.manage().window().maximize();

       //Implicit wait for all element
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       
       //Create webdriver wait object (max wait for 10 second for steps)
       WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
       
       //Opening URL
       driver.get("https://demo.guru99.com/V1/index.php");
       
       //Entering UserID and Password
       wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("uid"))).sendKeys("mngr652550");
       System.out.println("Step 1: Entered UserId");
        
       
       wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("YqYsUvY");
       System.out.println("Step 2: Entered Password");
       
       // Wait for 3 seconds to observe the execution
       Thread.sleep(3000);
       
       //Click on login button
       wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("btnLogin"))).click();
       System.out.println("Step 3: Clicled on Login button");
       
       // Wait for 3 seconds to observe the execution
       Thread.sleep(3000);
       
       System.out.println("Result: Login successfully");
       
       //Quit Browser
       driver.quit();
       System.out.println("Step 4:Driver.quit");
       
       
       
       
	}

}
