package com.learning.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");

    public ProductsPage(WebDriver driver) {
        super(driver);                                   // 📤 passes driver up to BasePage → sets driver + wait
    }

    public String getTitle() {
        return getText(pageTitle);                       // 📖 "Products"
    }
}
