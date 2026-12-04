package saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void logIn() {
        loginAsStandardUser();
    }

    @Test(priority = 1)
    public void verifyHeaderCartIconOpensCart() {
        inventoryPage.openCart();
        waitForUrl("https://www.saucedemo.com/cart.html");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html", "Cart page should open when clicking the cart icon");
    }

    @Test(priority = 2)
    public void verifyHeaderMenuOpenAndClose() {
        menuPage.openMenu();
        Assert.assertTrue(menuPage.isMenuDisplayed(), "Menu should open when clicking the hamburger icon");

        menuPage.closeMenu();
        Assert.assertTrue(menuPage.isMenuClosed(), "Menu should close when clicking the cross icon");
    }

    @Test(priority = 3)
    public void verifyAddAndRemoveFromCartFunctionality() {
        // Add first item to the cart
        inventoryPage.addItemToCart(0);
        Assert.assertTrue(inventoryPage.verifyItemsInCart(1), "Failed to add the first item to the cart.");

        // Add second item to the cart
        inventoryPage.addItemToCart(1);
        Assert.assertTrue(inventoryPage.verifyItemsInCart(2), "Failed to add the second item to the cart.");

        // Remove the first item from the cart
        inventoryPage.removeItemFromCart(0);
        Assert.assertTrue(inventoryPage.verifyItemsInCart(1), "Failed to remove the first item from the cart.");
    }

    @Test(priority = 4)
    public void verifyProductFilters() {
        // Apply filter: Price (low to high)
        inventoryPage.selectFilterOption("Price (low to high)");
        Assert.assertTrue(inventoryPage.verifyProductsSortedByPriceLowToHigh(), "Products are not sorted by price low to high.");

        // Apply filter: Price (high to low)
        inventoryPage.selectFilterOption("Price (high to low)");
        Assert.assertTrue(inventoryPage.verifyProductsSortedByPriceHighToLow(), "Products are not sorted by price high to low.");

        // Apply filter: Name (A to Z)
        inventoryPage.selectFilterOption("Name (A to Z)");
        Assert.assertTrue(inventoryPage.verifyProductsSortedByNameAtoZ(), "Products are not sorted by name A to Z.");

        // Apply filter: Name (Z to A)
        inventoryPage.selectFilterOption("Name (Z to A)");
        Assert.assertTrue(inventoryPage.verifyProductsSortedByNameZtoA(), "Products are not sorted by name Z to A.");
    }
    @Test(priority = 5)
    public void verifyFooterXLink() {
        inventoryPage.clickSocialX();
        switchToNewTab();
        waitForUrlContains("x.com");
        Assert.assertTrue(driver.getCurrentUrl().contains("x.com/saucelabs"), "Should navigate to Sauce Labs X page");
    }

    @Test(priority = 6)
    public void verifyFooterFacebookLink() {
        inventoryPage.clickSocialFacebook();
        switchToNewTab();
        waitForUrlContains("facebook.com");
        Assert.assertTrue(driver.getCurrentUrl().contains("facebook.com/saucelabs"), "Should navigate to Sauce Labs Facebook page");
    }

    @Test(priority = 7)
    public void verifyFooterLinkedInLink() {
        inventoryPage.clickSocialLinkedIn();
        switchToNewTab();
        waitForUrlContains("linkedin.com");
        Assert.assertTrue(driver.getCurrentUrl().contains("linkedin.com/company/sauce-labs"), "Should navigate to Sauce Labs LinkedIn page");
    }

    @Test(priority = 8)
    public void verifyFooterPrivacyPolicyLink() {
        // Expects Privacy Policy to be a clickable link that navigates away from inventory.html
        Assert.assertTrue(inventoryPage.isPrivacyPolicyClickableLink(), "BUG: Privacy Policy in the footer is plain text, not a clickable link!");
        inventoryPage.clickPrivacyPolicyText();
        Assert.assertNotEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "Should navigate to Privacy Policy page");
    }
}