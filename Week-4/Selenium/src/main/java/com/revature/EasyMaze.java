package com.revature;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EasyMaze {
    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            driver = new ChromeDriver();
            driver.get("file://D:\\Revature-Training\\Week-4\\Activities\\Maze-Runner\\Easy-Maze.html");
            driver.manage().window().maximize();

            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            WebElement startButton = buttons.getFirst();
            WebElement finishButton = buttons.getLast();

            List<WebElement> rows = driver.findElements(By.className("row"));

            Map<Integer, WebElement> firstRowTargets = fillRowTargetMap(rows.getFirst());
            Map<Integer, WebElement> secondRowTargets = fillRowTargetMap(rows.get(1));
            Map<Integer, WebElement> thirdRowTargets = fillRowTargetMap(rows.getLast());

            Action completeMaze = new Actions(driver)
                    .moveToElement(startButton)
                    .click()
                    .moveToElement(firstRowTargets.get(0))
                    .moveToElement(firstRowTargets.get(1))
                    .moveToElement(firstRowTargets.get(2))
                    .moveToElement(firstRowTargets.get(3))
                    .moveToElement(secondRowTargets.get(1))
                    .moveToElement(thirdRowTargets.get(3))
                    .moveToElement(thirdRowTargets.get(2))
                    .moveToElement(thirdRowTargets.get(1))
                    .moveToElement(thirdRowTargets.get(0))
                    .click(finishButton)                    .click()
                    .build();

            completeMaze.perform();

            Alert alertMessage = driver.switchTo().alert();
            String message = alertMessage.getText();
            alertMessage.accept();

            System.out.println(message);
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    private static Map<Integer, WebElement> fillRowTargetMap(WebElement row) {
        Map<Integer, WebElement> targets = new HashMap<>();
        List<WebElement> divsInRow = row.findElements(By.tagName("div"));

        for (int i = 0; i < divsInRow.size(); i++) {
            WebElement div = divsInRow.get(i);
            targets.put(i, div);
        }

        return targets;
    }
}
