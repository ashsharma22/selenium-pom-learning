package appTest;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

/** Checks that a logged-in user can sign out. */
public class SignOutTest extends BaseTest {

    @Test
    public void verifyUserCanSignOut() {
        ProductsPage productsPage = loginAsDefaultUser();

        LoginPage afterSignOut = productsPage.header().signOut();

        Assert.assertTrue(afterSignOut.isOpen(), "Login page not shown after sign out");
    }
}