package com.revature.utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class Alerts {
    public static String getAlertText(WebDriver driver) {
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        alert.accept();

        return alertText;
    }
}
