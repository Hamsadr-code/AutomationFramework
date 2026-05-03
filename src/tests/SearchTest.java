package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SearchPage;
import base.BaseTest;

public class SearchTest extends BaseTest {

    SearchPage searchPage;

    @BeforeMethod
    public void setupPage() {
        searchPage = new SearchPage(driver); // driver comes from BaseTest
    }

    @Test(dataProvider = "searchData", dataProviderClass = utils.DataProviderUtil.class)
    public void searchTest(String product) {

        System.out.println("Testing input: " + product);

        searchPage.searchProduct(product);

        // Optional validation (basic)
        if (product.trim().isEmpty()) {
            System.out.println("Empty input - skipping validation");
            return;
        }

        // You can later add assertions here
    }
}