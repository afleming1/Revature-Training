package com.revature;

import com.revature.inFormed.utils.ResourceLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class EmployeeOverview {
    private static final String URL = ResourceLoader.getResource("public/xPathHero/Employee-Overview.html").toString();

    public static void complete(WebDriver driver) {
        driver.get(URL);
        driver.manage().window().maximize();

        getAllTdsWithMoney(driver);
        getFirstTrInTbody(driver);
        getLastTrInTbody(driver);
    }

    private static void getAllTdsWithMoney(WebDriver driver) {
        List<WebElement> cellsWithDollarSigns = driver.findElements(By.xpath("//td[contains(text(),'$')]"));

        for (WebElement cell : cellsWithDollarSigns) {
            System.out.println(cell.getText());
        }
    }

    private static void getFirstTrInTbody(WebDriver driver) {
        WebElement firstTr = driver.findElement(By.xpath("//tbody[position()=1]/tr[1]"));

        System.out.println(firstTr.getText());
    }

    private static void getLastTrInTbody(WebDriver driver) {
        WebElement lastTr = driver.findElement(By.xpath("//tbody//tr[last()]"));

        System.out.println(lastTr.getText());
    }
}
