package com.revature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class EmployeeOverview {
    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            driver = new ChromeDriver();
            driver.get("file://D:\\Revature-Training\\Week-4\\Activities\\XPath-Hero\\Employee-Overview.html");

            List<WebElement> cellsWithDollarSigns = driver.findElements(By.xpath("//td[contains(text(),'$')]"));

            for (WebElement cell : cellsWithDollarSigns) {
                System.out.println(cell.getText());
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
