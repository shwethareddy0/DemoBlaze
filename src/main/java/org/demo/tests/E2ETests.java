package org.demo.tests;

import org.demo.pages.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import static org.testng.Assert.*;


public class E2ETests extends Base {

    @Test
    public void E2ETests() {
//        1. Start on Nop Commerce
//        2. Add an Item to cart and Navigate to Cart
//        3. Accept TOS and click Checkout
//        3. a. Click checkout as guest (if else)
//        4. Fill out all the info on Checkout page (Next)
//        5. Click here for the order details
//        6. Validate Order details
//
//        HOMEPO > BYOC > CARTPAGE > CheckoutPage (Create) > Order Details PO

        HomePage homePage = new HomePage(driver);
        BYOCPage byocPage = new BYOCPage(driver);
        CartPage cartPage = new CartPage(driver);
//        Checkout
//        Order Details
        goToPage();
        homePage.clickCategory("Computers");
        homePage.clickSubCategory("Desktops");
        homePage.clickProduct("Build your own computer");
        byocPage.byoc();
        byocPage.clickShoppingCart();
        //homePage.clickShoppingCart();
        cartPage.clickCheckoutButton();
        driver.findElement(By.cssSelector(".button-1.checkout-as-guest-button")).click();
        wait.until(ExpectedConditions.titleContains("Checkout"));

//        Fill out info or click next and validate the Thank you page title
//        billing > Next > assertEquals(checkoutpage.getTitle.getText(),"")

        CheckoutPage checkoutpage = new CheckoutPage(driver);
        assertEquals(checkoutpage.getTitleElement().getText(), "Billing address");
        checkoutpage.fillOutBillingAddressAndClickNext();
        assertEquals(checkoutpage.getTitleElement().getText(), "Select shipping method");
        checkoutpage.selectShippingMethodAndClickNext();
        assertEquals(checkoutpage.getTitleElement().getText(), "Select payment method");
        checkoutpage.selectPaymentMethodAndClickNext();
        wait.until(ExpectedConditions.visibilityOf(checkoutpage.getTitleElement()));
        assertEquals(checkoutpage.getTitleElement().getText(), "Payment information");
        checkoutpage.verifyPaymentInformationAndClickNext();
        wait.until(ExpectedConditions.visibilityOf(checkoutpage.getTitleElement()));
        assertEquals(checkoutpage.getTitleElement().getText(), "Confirm your order");
        checkoutpage.confirmOrder();
        wait.until(ExpectedConditions.visibilityOf(checkoutpage.getTitleElement()));
        assertEquals(checkoutpage.getTitleElement().getText(), "Thank you");
        checkoutpage.clickForOrderDetails();
        wait.until(ExpectedConditions.visibilityOf(checkoutpage.getTitleElement()));
        assertEquals(checkoutpage.getTitleElement().getText(), "Order information");
        assertTrue(checkoutpage.getOrderNumberElement().getText().contains("ORDER #"));

    }



}
