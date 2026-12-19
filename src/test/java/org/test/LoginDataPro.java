package org.test;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Reusable.BaseClass;
import pojo.adaction.LoginPojo;
import pojo.adaction.SearchHotelPojo;

public class LoginDataPro extends BaseClass{
	@BeforeMethod
    public void openBrowser() {
        OpenChrome();
        maxWindow();
        ImplicityWait(10);
        launchurl("https://adactinhotelapp.com/");
    }

    // ===== Data list: username, password, should login work? =====
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"Sathik02", "Sathik02", true},    // valid user
            {"wronguser", "123", false},       // wrong user
            {"", "", false}                    // empty fields
        };
    }

    // ===== Runs 3 times, once per row =====
    @Test(dataProvider = "loginData")
    public void login(String username, String password, boolean shouldPass) {
        LoginPojo login = new LoginPojo();
        PassTheValues(login.getUsername(), username);
        PassTheValues(login.getPassword(), password);
        ButtonClick(login.getLogin());

        if (shouldPass) {
            SearchHotelPojo search = new SearchHotelPojo();
            String welcome = search.getNameshow().getAttribute("value");
            Assert.assertTrue(welcome.contains(username));
        } else {
            Assert.assertTrue(login.getLogin().isDisplayed());
        }
    }

    @AfterMethod
    public void closeBrowser() {
        QuitBrowser();
    }
}

