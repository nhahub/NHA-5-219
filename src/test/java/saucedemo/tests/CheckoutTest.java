package saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import saucedemo.pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    private CheckoutPage checkoutPage;

    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @BeforeMethod
    public void setUpCheckoutFlow() {
        loginAsStandardUser();
        checkoutPage = new CheckoutPage(driver);
        pause(800);

        // 1. إضافة المنتج إلى السلة
        click(By.id("add-to-cart-sauce-labs-backpack"));
        Assert.assertEquals(waitForVisible(By.className("shopping_cart_badge")).getText(), "1",
                "Cart badge should show 1 after adding an item");
        pause(800);

        // 2. فتح صفحة السلة والتحقق من المنتج
        click(By.className("shopping_cart_link"));
        waitForUrl("https://www.saucedemo.com/cart.html");
        Assert.assertTrue(waitForVisible(By.className("inventory_item_name")).getText().contains("Sauce Labs Backpack"),
                "Added product should appear in the cart");
        pause(1000);

        // 3. الانتقال إلى صفحة الـ Checkout
        click(By.id("checkout"));
        waitForUrl("https://www.saucedemo.com/checkout-step-one.html");
        pause(800);
    }

    @Test(priority = 1)
    public void verifyCompleteCheckoutFlow() {
        checkoutPage.enterShippingInformation("Omar", "Sherif", "22511");
        pause(800);
        checkoutPage.clickContinue();

        waitForUrl("https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutPage.getItemTotalText().contains("$29.99"),
                "Item total should reflect Sauce Labs Backpack price");
        Assert.assertTrue(checkoutPage.getTotalText().contains("Total:"),
                "Order summary should display final total");
        pause(1000);

        checkoutPage.clickFinish();
        waitForUrl("https://www.saucedemo.com/checkout-complete.html");

        Assert.assertEquals(checkoutPage.getCompleteHeader(), "Thank you for your order!",
                "Confirmation header should match expected order completion text");
        Assert.assertTrue(waitForInvisible(By.className("shopping_cart_badge")),
                "Cart badge should be cleared after completing checkout");
        pause(1200);
    }

    @Test(priority = 2)
    public void verifyCheckoutFailsWhenPostalCodeIsMissing() {
        checkoutPage.enterShippingInformation("Omar", "Sherif", "");
        pause(800);
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getErrorMessage(), "Error: Postal Code is required",
                "Should show required postal code error when postal code is empty");
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one.html"),
                "User should remain on step one when validation fails");
        pause(1000);
    }
}