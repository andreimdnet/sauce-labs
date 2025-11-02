import com.saucedemo.base.BaseTest;
import com.saucedemo.po.*;
import org.testng.annotations.Test;

import java.util.List;

import static com.saucedemo.constants.ProductNames.*;
import static com.saucedemo.constants.ProductNames.SAUCE_LABS_BIKE_LIGHT;
import static com.saucedemo.constants.ProductNames.SAUCE_LABS_FLEECE_JACKET;
import static com.saucedemo.constants.ProductNames.SAUCE_LABS_ONESIE;
import static org.testng.Assert.*;

public class IntermediateTests extends BaseTest {

    @Test
    public void verifyCounterAndButtonStatesOnProductsPage() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginWithJsonCredentials();

        ProductsPage productsPage = new ProductsPage();
        List<String> allProducts = allProductsTestData();
        for(int i=0; i<allProducts.size(); i++) {
            productsPage.addToCart(allProducts.get(i));
            assertEquals(productsPage.getButtonStateForProduct(allProducts.get(i)), "Remove");
            assertEquals(productsPage.header.getCartCounter(), i+1);
        }

        for(int i=allProducts.size()-1; i>=0; i--) {
            productsPage.removeFromCart(allProducts.get(i));
            assertEquals(productsPage.getButtonStateForProduct(allProducts.get(i)), "Add to cart");
            assertEquals(productsPage.header.getCartCounter(), i);
        }
    }

    @Test
    public void verifyProductRemovalFromCartPage() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginWithJsonCredentials();

        ProductsPage productsPage = new ProductsPage();
        List<String> allProducts = allProductsTestData();

        for (final String product : allProducts) {
            productsPage.addToCart(product);
            assertEquals(productsPage.getButtonStateForProduct(product), "Remove");
        }

        CartPage cartPage = productsPage.header.openCart();
        assertEquals(cartPage.getCountOfCartProducts(), 6);

        for(int i=allProducts.size()-1; i>=0; i--) {
            cartPage.removeFromCart(allProducts.get(i));
            if (i > 0) {
                assertEquals(cartPage.getCountOfCartProducts(), i);
                assertEquals(cartPage.header.getCartCounter(), i);
            } else {
                assertEquals(cartPage.header.getCartCounter(), i);
            }
            cartPage.continueShopping();
            assertEquals(productsPage.getButtonStateForProduct(allProducts.get(i)), "Add to cart");
            productsPage.header.openCart();
        }
        assertTrue(cartPage.containsNoItemsInCart());
    }

    @Test
    public void verifyCancelPurchase() {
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

        productsPage = checkoutOverviewPage.cancel();
        assertEquals(productsPage.getButtonStateForProduct(SAUCE_LABS_ONESIE), "Remove");
        assertEquals(productsPage.getButtonStateForProduct(SAUCE_LABS_BIKE_LIGHT), "Remove");
        assertEquals(productsPage.getButtonStateForProduct(SAUCE_LABS_FLEECE_JACKET), "Remove");
        assertEquals(productsPage.getButtonStateForProduct(SAUCE_LABS_BACKPACK), "Add to cart");
        assertEquals(productsPage.getButtonStateForProduct(TEST_ALL_THE_THINGS_TSHIRT_RED), "Add to cart");
    }
}
