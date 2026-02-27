package org.demo.tests;

import org.demo.pages.Base;
import org.demo.pages.HomePage;
import org.demo.pages.RegisterPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import static org.testng.Assert.*;

public class NopTests extends Base {
    HashMap<String, String> credentials = new HashMap<>();
    private String email;
    private String password;
    private String[] tabs;

    @Test
    public void registerTest() {
        RegisterPage page = new RegisterPage(driver);
        page.goToPage();
        credentials = page.registerUser();
//        Getter Setter Way
        email = page.getEmail();
        password = page.getPassword();
        assertEquals(driver.findElement(By.cssSelector(".result")).getText(),"Your registration completed");
    }

    @Test
    public void registerWithUserTest(){
        RegisterPage page=new RegisterPage(driver);
        page.goToPage();
        String email="robsmith" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))+ "gmail.com";
        page.registerUser(email,"paswword456");
    }

//    @Test
//    public void clickTheTopMenuTest(){
//        HomePage homePage=new HomePage(driver);
////     homePage.goToHomePage();
//        tabs= homePage.getTabs();
//        for (int i = 0; i < tabs.length; i++) {
//            homePage.clickTheTopMenu(this.tabs[i]);
//            assertTrue(driver.getTitle().contains(this.tabs[i]), "Your store. "+this.tabs[i]);
//        }
//    }


}
