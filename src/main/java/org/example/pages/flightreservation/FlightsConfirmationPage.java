package org.example.pages.flightreservation;

import org.example.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlightsConfirmationPage extends AbstractPage {
    public static final Logger log = LoggerFactory.getLogger(FlightsConfirmationPage.class);
    @FindBy(css = ".card-body > div:nth-child(3) > div > p")
    private WebElement totalPriceElement;
    @FindBy(css = ".card-body > div:nth-child(1) > div > p")
    private WebElement flightConfirmationElement;

    public FlightsConfirmationPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isAt() {
        this.wait.until(ExpectedConditions.visibilityOf(this.flightConfirmationElement));
        return this.flightConfirmationElement.isDisplayed();
    }

    public String getPrice() {
        String confirmation = this.flightConfirmationElement.getText();
        String price = this.totalPriceElement.getText();
        log.info("Flight Confirmation# : {}", confirmation);
        log.info("Total Price : {}", price);
        return price;
    }
}
