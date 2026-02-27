package org.demo.tests;

import org.demo.pages.BYOCPage;
import org.demo.pages.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import javax.swing.*;

import static org.testng.Assert.*;

public class BYOCTests extends Base {

    @Test
    public void displayTest() {

        goToPage("https://nop-qa.portnov.com/build-your-own-computer");

//        Create an instance of the page object
        BYOCPage byoc = new BYOCPage(driver);

//       Verify the Title
        assertEquals(driver.getTitle(), "Your store. Build your own computer");

//        Verify the Header
        assertTrue(byoc.getHeaderElement().isDisplayed(), "Header is NOT displayed");

//       Verify the Processor
        assertTrue(byoc.getProcessorElement().isDisplayed(), "Processor is NOT displayed");

//       Verify the RAM
        assertTrue(byoc.getRAMElement().isDisplayed(), "RAM is NOT displayed");

//       Verify the Hard Disk Drive(HDD)
        for (WebElement element : byoc.getHDDElements()) {
//           System.out.println(element.getText()); - to check what is being printed
            assertTrue(element.isDisplayed(), "HDD options are NOT displayed");
        }

//       Verify the OperatingSystem(OS)
        for (WebElement element : byoc.getOSElements()) {
            assertTrue(element.isDisplayed(), "OS options are NOT displayed");
        }

//       Verify the Software
        for (WebElement element : byoc.getSoftwareElements()) {
            assertTrue(element.isDisplayed(), "Software options are displayed");
        }
    }

    @Test
    public void addToCartTest() {

//        Go to page
        goToPage("https://nop-qa.portnov.com/build-your-own-computer");
        BYOCPage byoc = new BYOCPage(driver);

//        Select 2.2 GHz Intel Pentium Dual-Core E2200
        Select processorSelect = new Select(byoc.getProcessorElement());
        processorSelect.selectByVisibleText("2.2 GHz Intel Pentium Dual-Core E2200");

//        Select 8GB [+$60.00]
        Select RAMSelect = new Select(byoc.getRAMElement());
        RAMSelect.selectByVisibleText("8GB [+$60.00]");

//        select HDD 400GM
        byoc.getHDDElements().getLast().click();

//        Select Vista Premium
        byoc.getOSElements().getLast().click();

//        Select ALL THE SOFTWARE!!!!!
        byoc.getSoftwareElements().get(1).click();
        byoc.getSoftwareElements().get(2).click();
//        for(WebElement element:byoc.getSoftwareElements()){
//            if(element.getTagName().element.click()){
//                element.click();
//            }
//        }

//        Add to cart
        byoc.getAddToCartElement().click();

//        Verify the success Message/Notification
        wait.until(ExpectedConditions.visibilityOf(byoc.getNotificationElement()));
        assertEquals(byoc.getNotificationElement().getText(), "The product has been added to your shopping cart");
    }

    @Test
    public void addBYOCE2E() {
//        Start on Main page
//        Click on Computers
//        Click on Desktop
//        Select BYOC
        goToPage("https://nop-qa.portnov.com/build-your-own-computer");
//        Fill out with default
        BYOCPage byoc = new BYOCPage(driver);
        byoc.byoc();
//        Go to Cart
//        Fill out info
//        Click Purchase
//        Verify Purchase
    }


}
