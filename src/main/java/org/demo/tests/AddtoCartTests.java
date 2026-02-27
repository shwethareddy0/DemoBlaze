package org.demo.tests;

import org.demo.pages.BYOCPage;
import org.demo.pages.Base;
import org.demo.pages.CartPage;
import org.demo.pages.HomePage;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class AddtoCartTests extends Base {

    @Test
    public void addToCart() {
//        1. Go to Nop
//        2. Click on Computers > Desktop > BYOC
//        3. Fill out info and add to cart
//        4. Go to Cart
//        5. Verify all the info (Product, Price, QTY Total, Delete)
        goToPage();
        HomePage homepage = new HomePage(driver);
        homepage.clickCategory("Computers");
        homepage.clickSubCategory("Desktops");
        homepage.clickProduct("Build your own computer");
        BYOCPage byocPage = new BYOCPage(driver);
        byocPage.byoc();
        homepage.clickShoppingCart();
        CartPage cartPage = new CartPage(driver);
//        Verification 1
        assertTrue(cartPage.getCartProductInfo("Build your own computer").contains("Build your own computer"), "Error");
//        Validate the Price
        assertTrue(cartPage.getCartProductPrice("Build your own computer").contains("$1,485.00"), "Error");
        assertTrue(cartPage.getCartProductQuantity("Build your own computer").contains("1"), "Error");
        assertTrue(cartPage.getCartProductTotal("Build your own computer").contains("$1,485.00"), "Error");
        assertTrue(cartPage.getDeleteButton("Build your own computer").isDisplayed(), "Not displayed");

//        Optional Create at test to Update the Cart/
//        Create Test to add 2 items, and delete one


    }


}
