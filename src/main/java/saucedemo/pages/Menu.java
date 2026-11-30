package saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Menu {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By openMenuButton = By.id("react-burger-menu-btn");
    private By closeMenuButton = By.id("react-burger-cross-btn");
    private By menuContainer = By.className("bm-menu-wrap");
    private By allItemsLink = By.id("inventory_sidebar_link");
    private By aboutLink = By.id("about_sidebar_link");
    private By logoutLink = By.id("logout_sidebar_link");
    private By resetAppStateLink = By.id("reset_sidebar_link");

    // Constructor
    public Menu(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void openMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(openMenuButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(menuContainer));
    }

    public void closeMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(closeMenuButton)).click();
    }

    public void clickAllItems() {
        wait.until(ExpectedConditions.elementToBeClickable(allItemsLink)).click();
    }

    public void clickAbout() {
        wait.until(ExpectedConditions.elementToBeClickable(aboutLink)).click();
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public void clickResetAppState() {
        wait.until(ExpectedConditions.elementToBeClickable(resetAppStateLink)).click();
    }

    // Verification helpers
    public boolean isMenuDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(menuContainer)).isDisplayed();
    }

    public boolean isMenuClosed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(menuContainer));
    }
}