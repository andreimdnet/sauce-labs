package com.saucedemo.constants;

import java.util.ArrayList;
import java.util.List;

public class ProductNames {
    private ProductNames() { }
    public static final String SAUCE_LABS_BACKPACK = "Sauce Labs Backpack";
    public static final String SAUCE_LABS_BOLT_TSHIRT = "Sauce Labs Bolt T-Shirt";
    public static final String SAUCE_LABS_ONESIE = "Sauce Labs Onesie";
    public static final String SAUCE_LABS_BIKE_LIGHT = "Sauce Labs Bike Light";
    public static final String SAUCE_LABS_FLEECE_JACKET = "Sauce Labs Fleece Jacket";
    public static final String TEST_ALL_THE_THINGS_TSHIRT_RED = "Test.allTheThings() T-Shirt (Red)";

    public static List<String> allProductsTestData() {
        List<String> all = new ArrayList<>();
        all.add(SAUCE_LABS_BACKPACK);
        all.add(SAUCE_LABS_BOLT_TSHIRT);
        all.add(SAUCE_LABS_ONESIE);
        all.add(SAUCE_LABS_BIKE_LIGHT);
        all.add(SAUCE_LABS_FLEECE_JACKET);
        all.add(TEST_ALL_THE_THINGS_TSHIRT_RED);
        return all;
    }
}
