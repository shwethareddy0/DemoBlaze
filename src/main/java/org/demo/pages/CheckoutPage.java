package org.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckoutPage {

    @FindBy(css = "div[class='page-title'] h1")
    private WebElement titleElement;

    @FindBy(css = "#BillingNewAddress_FirstName")
    private WebElement firstNameElement;

    @FindBy(css = "#BillingNewAddress_LastName")
    private WebElement lastNameElement;

    @FindBy(css = "#BillingNewAddress_Email")
    private WebElement emailElement;

    @FindBy(css = "#BillingNewAddress_CountryId")
    private WebElement countryDropdown;

    @FindBy(css = "#BillingNewAddress_StateProvinceId")
    private WebElement stateProvinceDropdown;

    @FindBy(css = "#BillingNewAddress_City")
    private WebElement cityElement;

    @FindBy(css = "#BillingNewAddress_Address1")
    private WebElement address1Element;

    @FindBy(css = "#BillingNewAddress_ZipPostalCode")
    private WebElement zipCodeElement;

    @FindBy(css = "#BillingNewAddress_PhoneNumber")
    private WebElement phoneNumberElement;

    @FindBy(css = "#billingaddress-next-button")
    private WebElement addressNextButtonElement;

    @FindBy(css = "#shippingoption_0")
    private List<WebElement> shippingOptionElements;

    @FindBy(css = "button[name='nextstep']")
    private WebElement nextButtonElement;

    @FindBy(css = "#paymentmethod_0")
    private List<WebElement> paymentMethodElements;

    @FindBy(xpath = "//a[normalize-space()='Click here for order details.']")
    private WebElement orderDetailsLinkElement;


    @FindBy(css = "div[class='order-number'] strong")
    private WebElement orderNumberElement;


    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        PageFactory.initElements(driver, this);
    }

    public void fillOutBillingAddressAndClickNext() {
        firstNameElement.sendKeys("abc");
        lastNameElement.sendKeys("xyz");
        emailElement.sendKeys("test12@test.com");
        Select countrySelect = new Select(getCountryDropdown());
        countrySelect.selectByVisibleText(("United States of America"));
        Select stateProvinceSelect = new Select(getStateProvinceDropdown());
        stateProvinceSelect.selectByVisibleText(("California"));
        cityElement.sendKeys("Rippon");
        address1Element.sendKeys("111,Main st");
        zipCodeElement.sendKeys("12345");
        phoneNumberElement.sendKeys("6876437647");
        getAddressNextButtonElement().click();
    }

    public void selectShippingMethodAndClickNext() {
        getShippingOptionElements().getFirst().click();
        getNextButtonElement().click();
    }

    public void selectPaymentMethodAndClickNext() {
        getPaymentMethodElements().getFirst().click();
        getNextButtonElement().click();
    }

    public void verifyPaymentInformationAndClickNext() {
        getNextButtonElement().click();
    }

    public void confirmOrder() {
        getNextButtonElement().click();
    }

//    public void thankYouPage(){
//        getNextButtonElement().click();
//    }

    public void clickForOrderDetails() {
        getOrderDetailsLinkElement().click();
    }

//    Getters

    public WebElement getTitleElement() {
        return titleElement;
    }

    public WebElement getCountryDropdown() {
        return countryDropdown;
    }

    public WebElement getStateProvinceDropdown() {
        return stateProvinceDropdown;
    }

    public WebElement getAddressNextButtonElement() {
        return addressNextButtonElement;
    }

    public List<WebElement> getShippingOptionElements() {
        return shippingOptionElements;
    }

    public WebElement getNextButtonElement() {
        return nextButtonElement;
    }

    public List<WebElement> getPaymentMethodElements() {
        return paymentMethodElements;
    }

    public WebElement getOrderDetailsLinkElement() {
        return orderDetailsLinkElement;
    }

    public WebElement getOrderNumberElement() {
        return orderNumberElement;
    }


}
