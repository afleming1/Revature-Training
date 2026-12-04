package com.revature.inFormed.utils;

import org.openqa.selenium.WebElement;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Helper {
    public static void printResults(PrintStream originalOut, ByteArrayOutputStream capturedStream) {
        System.out.flush();
        System.setOut(originalOut);

        String consoleOutput = capturedStream.toString();
        System.out.println(consoleOutput);

        double totalMilliseconds = 0;
        Pattern pattern = Pattern.compile("Time(?: taken)?:\\s(\\d+(?:\\.\\d+)?)");
        Matcher matcher = pattern.matcher(consoleOutput);

        while (matcher.find()) {
            totalMilliseconds += Double.parseDouble(matcher.group(1));
        }

        double totalSeconds = totalMilliseconds / 1000.0;

        System.out.printf("Total Time: %.3f seconds - (%.0f milliseconds)", totalSeconds, totalMilliseconds);
    }
}
