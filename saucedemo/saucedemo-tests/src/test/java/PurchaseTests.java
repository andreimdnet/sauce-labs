import com.saucedemo.base.BaseTest;
import static com.saucedemo.constants.ProductNames.*;

import com.saucedemo.po.*;
import static org.testng.Assert.*;
import com.saucedemo.utils.TestUtil;
import org.testng.annotations.Test;
import java.math.BigDecimal;
import java.util.List;

public class PurchaseTests extends BaseTest {

    @Test
    public void verifyPurchaseSingleProduct() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginWithJsonCredentials();

        ProductsPage productsPage = new ProductsPage();
        productsPage.addToCart(SAUCE_LABS_BOLT_TSHIRT);
        assertEquals(productsPage.header.getCartCounter(), 1, "Mismatch on cart counter");

        CartPage cartPage = productsPage.header.openCart();
        assertTrue(cartPage.containsProduct(SAUCE_LABS_BOLT_TSHIRT));

        CheckoutInformationPage checkoutInformationPage = cartPage.checkout();
        CheckoutOverviewPage checkoutOverviewPage = checkoutInformationPage
                .typeFirstName("Christian")
                .typeLastName("Bale")
                .typePostalCode("123")
                .proceed();

        assertTrue(checkoutOverviewPage.containsProduct(SAUCE_LABS_BOLT_TSHIRT));
        performValidationsStartingFrom(checkoutOverviewPage);
    }

    @Test
    public void verifyPurchaseMultipleProducts() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginWithJsonCredentials();

        ProductsPage productsPage = new ProductsPage();
        productsPage
                .addToCart(SAUCE_LABS_BIKE_LIGHT)
                .addToCart(SAUCE_LABS_FLEECE_JACKET)
                .addToCart(SAUCE_LABS_ONESIE);

        assertEquals(productsPage.header.getCartCounter(), 3, "Mismatch on cart counter");

        CartPage cartPage = productsPage.header.openCart();
        assertTrue(cartPage.containsProduct(SAUCE_LABS_FLEECE_JACKET));
        assertTrue(cartPage.containsProduct(SAUCE_LABS_BIKE_LIGHT));
        assertTrue(cartPage.containsProduct(SAUCE_LABS_ONESIE));

        CheckoutInformationPage checkoutInformationPage = cartPage.checkout();
        CheckoutOverviewPage checkoutOverviewPage = checkoutInformationPage
                .typeFirstName("Christian")
                .typeLastName("Bale")
                .typePostalCode("123")
                .proceed();

        assertTrue(checkoutOverviewPage.containsProduct(SAUCE_LABS_BIKE_LIGHT));
        assertTrue(checkoutOverviewPage.containsProduct(SAUCE_LABS_ONESIE));
        assertTrue(checkoutOverviewPage.containsProduct(SAUCE_LABS_FLEECE_JACKET));

        performValidationsStartingFrom(checkoutOverviewPage);
    }

    @Test
    public void verifyPurchaseAllProducts() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginWithJsonCredentials();

        ProductsPage productsPage = new ProductsPage();
        List<String> allProducts = allProductsTestData();
        for (final String product : allProducts) {
            productsPage.addToCart(product);
        }
        assertEquals(productsPage.header.getCartCounter(), 6, "Mismatch on cart counter");

        CartPage cartPage = productsPage.header.openCart();
        for (final String cartProduct: allProducts) {
            assertTrue(cartPage.containsProduct(cartProduct));
        }

        CheckoutInformationPage checkoutInformationPage = cartPage.checkout();
        CheckoutOverviewPage checkoutOverviewPage = checkoutInformationPage
                .typeFirstName("Christian")
                .typeLastName("Bale")
                .typePostalCode("123")
                .proceed();

        for (final String overviewProduct : allProducts) {
            assertTrue(checkoutOverviewPage.containsProduct(overviewProduct));
        }

        assertEquals(checkoutOverviewPage.getPaymentInfoText(), "SauceCard #31337");
        assertEquals(checkoutOverviewPage.getShippingInfoText(), "Free Pony Express Delivery!");

        performValidationsStartingFrom(checkoutOverviewPage);
    }

    private void performValidationsStartingFrom(CheckoutOverviewPage checkoutOverviewPage) {
        BigDecimal total = TestUtil.getTotal();
        BigDecimal tax = TestUtil.estimateTax(total);
        BigDecimal fullAmount = total.add(tax);
        log.info("Calculated total: {} with tax: {}, summing up to: {}", total, tax, fullAmount);

        assertEquals(checkoutOverviewPage.getSubtotalText(), "Item total: $" + total);
        assertEquals(checkoutOverviewPage.getTaxText(), "Tax: $" + tax);
        assertEquals(checkoutOverviewPage.getTotalText(), "Total: $" + fullAmount);

        CheckoutCompletePage checkoutCompletePage = checkoutOverviewPage.finish();
        assertTrue(checkoutCompletePage.isSuccessIconDisplayed());
        assertEquals(checkoutCompletePage.getThankYouText(), "Thank you for your order!");
        assertEquals(checkoutCompletePage.getEndMessageText()
                , "Your order has been dispatched, and will arrive just as fast as the pony can get there!");
    }
}
