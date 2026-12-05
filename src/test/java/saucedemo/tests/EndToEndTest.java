package saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends BaseTest {

    @Test(priority = 1)
    public void verifyCompleteUserPurchaseAndLogoutFlow() {
        loginPage.login("standard_user", "secret_sauce");
        waitForUrl("https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products",
                "User should land on the Inventory page after login");

        inventoryPage.selectFilterOption("Price (low to high)");
        Assert.assertTrue(inventoryPage.verifyProductsSortedByPriceLowToHigh(),
                "Products should be sorted from lowest to highest price");

        inventoryPage.addProductBySlug("sauce-labs-onesie");      // $7.99
        inventoryPage.addProductBySlug("sauce-labs-backpack");    // $29.99
        Assert.assertTrue(inventoryPage.verifyItemsInCart(2),
                "Cart badge should display 2 after adding two products");

        inventoryPage.openCart();
        waitForUrl("https://www.saucedemo.com/cart.html");
        Assert.assertEquals(cartPage.getCartItemsCount(), 2,
                "Cart should list both selected products");
        Assert.assertTrue(cartPage.getItemNames().contains("Sauce Labs Backpack"),
                "Sauce Labs Backpack should be present in the cart");

        cartPage.removeItemByIndex(0);
        Assert.assertEquals(cartPage.getCartItemsCount(), 1,
                "Cart should contain 1 item after removing Onesie");

        cartPage.clickCheckout();
        waitForUrl("https://www.saucedemo.com/checkout-step-one.html");

        checkoutPage.enterShippingInformation("Omar", "Sherif", "22511");
        checkoutPage.clickContinue();
        waitForUrl("https://www.saucedemo.com/checkout-step-two.html");

        Assert.assertTrue(checkoutPage.getItemTotalText().contains("$29.99"),
                "Overview item total should reflect Sauce Labs Backpack ($29.99)");
        Assert.assertTrue(checkoutPage.getTotalText().contains("Total:"),
                "Overview should display final order total with tax");

        checkoutPage.clickFinish();
        waitForUrl("https://www.saucedemo.com/checkout-complete.html");

        Assert.assertEquals(checkoutPage.getCompleteHeader(), "Thank you for your order!",
                "Order completion confirmation message should appear");
        Assert.assertTrue(cartPage.isCartBadgeAbsent(),
                "Cart badge should be cleared after completing the order");

        menuPage.openMenu();
        Assert.assertTrue(menuPage.isMenuDisplayed(),
                "Sidebar menu should open after clicking hamburger icon");

        menuPage.clickLogout();
        waitForUrl("https://www.saucedemo.com/");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/",
                "User should be redirected back to the login screen after logout");
    }
}