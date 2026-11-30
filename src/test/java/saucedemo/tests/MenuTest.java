package saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import saucedemo.pages.Menu;

public class MenuTest extends BaseTest {

    private Menu menuPage;

    @BeforeMethod
    public void setUpMenuPage() {
        loginAsStandardUser();
        menuPage = new Menu(driver);
    }

    @Test(priority = 1)
    public void verifyOpenMenuBar() {
        menuPage.openMenu();
        Assert.assertTrue(menuPage.isMenuDisplayed(), "Menu Bar should be visible after clicking the menu button");
    }

    @Test(priority = 2)
    public void verifyCloseMenuBar() {
        menuPage.openMenu();
        menuPage.closeMenu();
        Assert.assertTrue(menuPage.isMenuClosed(), "Menu Bar should be hidden after clicking close button");
    }

    @Test(priority = 3)
    public void verifyAllItemsLink() {
        click(By.className("shopping_cart_link"));
        waitForUrl("https://www.saucedemo.com/cart.html");
        waitForVisible(By.id("checkout"));

        menuPage.openMenu();
        menuPage.clickAllItems();

        waitForUrl("https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test(priority = 4)
    public void verifyAboutLink() {
        menuPage.openMenu();
        menuPage.clickAbout();

        waitForUrlContains("saucelabs.com");
        Assert.assertTrue(driver.getCurrentUrl().contains("saucelabs.com"), "URL should navigate to Sauce Labs");
    }

    @Test(priority = 5)
    public void verifyLogoutLink() {
        menuPage.openMenu();
        menuPage.clickLogout();

        waitForUrl("https://www.saucedemo.com/");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(waitForVisible(By.id("login-button")).isDisplayed());
    }

    @Test(priority = 6)
    public void verifyResetAppState() {
        click(By.id("add-to-cart-sauce-labs-backpack"));
        Assert.assertEquals(waitForVisible(By.className("shopping_cart_badge")).getText(), "1");

        menuPage.openMenu();
        menuPage.clickResetAppState();

        boolean isBadgeGone = waitForInvisible(By.className("shopping_cart_badge"));
        Assert.assertTrue(isBadgeGone, "Cart badge should disappear after Reset App State");
    }
}