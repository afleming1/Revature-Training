package com.revature;

import com.revature.inFormed.utils.DriverManager;
import com.revature.inFormed.utils.Helper;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {
        boolean headless = false;

        try {
            WebDriver driver = DriverManager.getDriver(headless);

            PrintStream originalOut = System.out;
            ByteArrayOutputStream capturedStream = new ByteArrayOutputStream();

            System.setOut(new PrintStream(capturedStream));

            //InFormed.doInformedChallenges(driver);
            //MazeRunner.solveEasyMaze(driver);
            //MazeRunner.solveMediumMaze(driver);
            EmployeeOverview.complete(driver);
            Helper.printResults(originalOut, capturedStream);
        } finally {
            DriverManager.quitDriver();
        }
    }
}
