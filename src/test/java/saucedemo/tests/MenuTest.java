package saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MenuTest extends BaseTest {


    @BeforeMethod
    public void setUpMenuPage() {
        loginAsStandardUser();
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

@Test(priority = 7)
    public void verifyButtonResetsAfterResetAppState() {
        click(By.id("add-to-cart-sauce-labs-backpack"));
        menuPage.openMenu();
        menuPage.clickResetAppState();

        String currentButtonText = driver.findElement(By.xpath("(//button[contains(@class,'btn_inventory')])[1]")).getText();
        Assert.assertEquals(currentButtonText, "Add to cart", "Bug: Product button remained 'Remove' instead of resetting to 'Add to cart'");
    }

    @Test(priority = 8)
    public void verifyAboutLinkWithProblemUser() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("problem_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        menuPage.openMenu();
        click(By.id("about_sidebar_link"));

        Assert.assertEquals(driver.getCurrentUrl(), "https://saucelabs.com/", "Bug: About link redirected problem_user to a 404 Error page instead of Sauce Labs homepage");
    }
}    
