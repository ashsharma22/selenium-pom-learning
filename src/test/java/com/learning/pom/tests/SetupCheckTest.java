package com.learning.pom.tests;

import com.learning.pom.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SetupCheckTest extends BaseTest {
    @Test
    public void browserOpensLoginPage() {

        Assert.assertEquals(driver.getTitle(), "Swag Labs", "Page Title");
    }
}
