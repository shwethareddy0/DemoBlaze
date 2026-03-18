package org.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class GalleriesTests {

    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
//        Used for Init or setup
        System.out.println("Before Class");
        driver = new ChromeDriver();
        driver.manage().window().maximize();


    }
//    @BeforeMethod
//    public void beforeMethod(){
//        System.out.println("Before Method");
//    }

    @Test
    public void demoBlaze() throws InterruptedException {
        driver.get("https://www.demoblaze.com/index.html");
//        Find element
        waitSeconds(2);
        driver.findElement(By.cssSelector("#login2")).click();
        waitSeconds(3);
        driver.findElement(By.cssSelector("#loginusername")).sendKeys("shiny@1234");
        driver.findElement(By.cssSelector("#loginpassword")).sendKeys("panda@1234");
        driver.findElement(By.cssSelector("button[onclick='logIn()']")).click();
        waitSeconds(5);
//      Verify Gallery is displayed.
        driver.findElement(By.cssSelector("#tbodyid"));
        waitSeconds(2);
        driver.findElement(By.cssSelector("#logout2")).click();
        waitSeconds(1);
    }

    public void waitSeconds(int seconds) throws InterruptedException {
        Thread.sleep(seconds * 1000);
    }

//    @AfterMethod
//    public void afterMethod(){
//        System.out.println("After Method");
//    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class");
        driver.quit();
    }


}
