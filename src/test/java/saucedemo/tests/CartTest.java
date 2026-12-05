package saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import saucedemo.pages.CartPage;

public class CartTest extends BaseTest {

    private CartPage cartPage;

    @BeforeMethod
    public void setUpCartTest() {
        loginAsStandardUser();
        cartPage = new CartPage(driver);
    }

    @Test(priority = 1)
    public void verifyAddedItemsAppearInCartWithMatchingCount() {
        click(By.id("add-to-cart-sauce-labs-backpack"));
        click(By.id("add-to-cart-sauce-labs-bike-light"));

        Assert.assertEquals(cartPage.getCartBadgeText(), "2",
                "Cart badge should show 2 after adding two products");

        click(By.className("shopping_cart_link"));
        waitForUrl("https://www.saucedemo.com/cart.html");

        Assert.assertEquals(cartPage.getCartItemsCount(), 2,
                "Cart list should contain 2 items");
        Assert.assertTrue(cartPage.getItemNames().contains("Sauce Labs Backpack"),
                "Backpack should be listed in the cart");
        Assert.assertTrue(cartPage.getItemNames().contains("Sauce Labs Bike Light"),
                "Bike Light should be listed in the cart");
    }

    @Test(priority = 2)
    public void verifyRemoveItemUpdatesCartAndBadge() {
        click(By.id("add-to-cart-sauce-labs-backpack"));
        click(By.className("shopping_cart_link"));
        waitForUrl("https://www.saucedemo.com/cart.html");

        Assert.assertEquals(cartPage.getCartItemsCount(), 1);
        cartPage.removeItemByIndex(0);

        Assert.assertEquals(cartPage.getCartItemsCount(), 0,
                "Cart should have 0 items after removing the only product");
        Assert.assertTrue(cartPage.isCartBadgeAbsent(),
                "Cart badge should disappear when cart becomes empty");
    }

    @Test(priority = 3)
    public void verifyContinueShoppingKeepsItemsInCart() {
        click(By.id("add-to-cart-sauce-labs-backpack"));
        click(By.className("shopping_cart_link"));
        waitForUrl("https://www.saucedemo.com/cart.html");

        cartPage.clickContinueShopping();
        waitForUrl("https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(cartPage.getCartBadgeText(), "1",
                "Cart badge should still show 1 after returning to inventory");
    }

    @Test(priority = 4)
    public void verifyNavigateFromCartToCheckout() {
        click(By.id("add-to-cart-sauce-labs-backpack"));
        click(By.className("shopping_cart_link"));
        waitForUrl("https://www.saucedemo.com/cart.html");

        cartPage.clickCheckout();
        waitForUrl("https://www.saucedemo.com/checkout-step-one.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one.html"),
                "Clicking Checkout should navigate to step one");
    }

    @Test(priority = 5)
    public void verifyCheckoutFailsWhenCartIsEmpty() {
        click(By.className("shopping_cart_link"));
        waitForUrl("https://www.saucedemo.com/cart.html");

        Assert.assertEquals(cartPage.getCartItemsCount(), 0,
                "Cart should be empty before clicking Checkout");

        cartPage.clickCheckout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html",
                "Bug: System allowed proceeding to checkout with an empty cart");
    }
}