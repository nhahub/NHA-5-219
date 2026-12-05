package saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By pageTitle = By.className("title");
    private By addToCartButtons = By.cssSelector("button[id^='add-to-cart']");
    private By removeButtons = By.cssSelector("button[id^='remove']");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");
    private By sortDropdown = By.className("product_sort_container");
    private By itemPrices = By.className("inventory_item_price");
    private By itemNames = By.className("inventory_item_name");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Page Info & Navigation
    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    // Cart Actions
    public void addItemToCart(int index) {
        List<WebElement> buttons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(addToCartButtons));
        buttons.get(index).click();
    }

    public void removeItemFromCart(int index) {
        List<WebElement> buttons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(removeButtons));
        buttons.get(index).click();
    }

    public boolean verifyItemsInCart(int expectedCount) {
        if (expectedCount == 0) {
            return driver.findElements(cartBadge).isEmpty();
        }
        String badgeText = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
        return Integer.parseInt(badgeText) == expectedCount;
    }

    // Filter / Sort Actions
    public void selectFilterOption(String visibleText) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        new Select(dropdown).selectByVisibleText(visibleText);
    }

    // Sorting Verifications
    public boolean verifyProductsSortedByPriceLowToHigh() {
        List<Double> actualPrices = getProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);
        return actualPrices.equals(expectedPrices);
    }

    public boolean verifyProductsSortedByPriceHighToLow() {
        List<Double> actualPrices = getProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        expectedPrices.sort(Collections.reverseOrder());
        return actualPrices.equals(expectedPrices);
    }

    public boolean verifyProductsSortedByNameAtoZ() {
        List<String> actualNames = getProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);
        return actualNames.equals(expectedNames);
    }

    public boolean verifyProductsSortedByNameZtoA() {
        List<String> actualNames = getProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());
        return actualNames.equals(expectedNames);
    }

    // Private Helpers
    private List<Double> getProductPrices() {
        List<WebElement> priceElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemPrices));
        List<Double> prices = new ArrayList<>();
        for (WebElement el : priceElements) {
            prices.add(Double.parseDouble(el.getText().replace("$", "")));
        }
        return prices;
    }

    private List<String> getProductNames() {
        List<WebElement> nameElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemNames));
        List<String> names = new ArrayList<>();
        for (WebElement el : nameElements) {
            names.add(el.getText());
        }
        return names;
    }

    private By socialXLink = By.cssSelector("a[data-test='social-x']");
    private By socialFacebookLink = By.cssSelector("a[data-test='social-facebook']");
    private By socialLinkedInLink = By.cssSelector("a[data-test='social-linkedin']");
    private By footerCopy = By.cssSelector("div[data-test='footer-copy']");

    public void clickSocialX() {
        wait.until(ExpectedConditions.elementToBeClickable(socialXLink)).click();
    }

    public void clickSocialFacebook() {
        wait.until(ExpectedConditions.elementToBeClickable(socialFacebookLink)).click();
    }

    public void clickSocialLinkedIn() {
        wait.until(ExpectedConditions.elementToBeClickable(socialLinkedInLink)).click();
    }

    public void clickPrivacyPolicyText() {
        wait.until(ExpectedConditions.elementToBeClickable(footerCopy)).click();
    }

    public boolean isPrivacyPolicyClickableLink() {
        // Checks if an <a> tag for Privacy Policy exists inside the footer
        return !driver.findElements(By.linkText("Privacy Policy")).isEmpty();
    }
    private By productImages = By.cssSelector(".inventory_item_img img");

    public boolean areAllProductImagesUnique() {
        List<WebElement> images = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productImages));
        java.util.Set<String> uniqueImageUrls = new java.util.HashSet<>();
        for (WebElement img : images) {
            uniqueImageUrls.add(img.getAttribute("src"));
        }
        return uniqueImageUrls.size() == images.size();
    }

    public void addProductBySlug(String productSlug) {
        By addBtn = By.id("add-to-cart-" + productSlug);
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();
    }

    public void removeProductBySlug(String productSlug) {
        By removeBtn = By.id("remove-" + productSlug);
        wait.until(ExpectedConditions.elementToBeClickable(removeBtn)).click();
    }

    public int getCartBadgeCount() {
        if (driver.findElements(cartBadge).isEmpty()) {
            return 0;
        }
        return Integer.parseInt(wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText());
    }
}