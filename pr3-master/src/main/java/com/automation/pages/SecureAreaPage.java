package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class SecureAreaPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By flashMessage = By.cssSelector("[data-test='error']");
    private By logoutButton = By.id("logout_sidebar_link");
    private By menuButton = By.id("react-burger-menu-btn");

    public SecureAreaPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String getFlashMessage() {
        WebElement flashElement = wait.until(visibilityOfElementLocated(flashMessage));
        return flashElement.getText();
    }

    public boolean isLogoutButtonDisplayed() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    public void clickLogoutButton() {
        WebElement menuButtonElement = wait.until(visibilityOfElementLocated(menuButton));
        menuButtonElement.click();
        WebElement logoutButtonElement = wait.until(visibilityOfElementLocated(logoutButton));
        logoutButtonElement.click();
    }
}
