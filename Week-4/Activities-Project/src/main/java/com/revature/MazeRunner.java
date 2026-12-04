package com.revature;

import com.revature.inFormed.utils.Alerts;
import com.revature.inFormed.utils.ResourceLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MazeRunner {
    private static final String EASY_URL = ResourceLoader.getResource("public/mazeRunner/Easy-Maze.html").toString();
    private static final String MEDIUM_URL = ResourceLoader.getResource("public/mazeRunner/Medium-Maze.html").toString();

    public static void solveEasyMaze(WebDriver driver) {
        driver.get(EASY_URL);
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
                .click(finishButton)
                .build();

        completeMaze.perform();

        String message = Alerts.getAlertText(driver);

        System.out.println(message);
    }

    public static void solveMediumMaze(WebDriver driver) {
        driver.get(MEDIUM_URL);
        driver.manage().window().maximize();

        List<WebElement> columns = driver.findElements(By.className("hop"));

        List<List<Boolean>> maze = new ArrayList<>();
        maze.add(fillValidSpotsList(columns.getFirst()));
        maze.add(fillValidSpotsList(columns.get(1)));
        maze.add(fillValidSpotsList(columns.get(2)));
        maze.add(fillValidSpotsList(columns.getLast()));

        int[] frogPosition = findFrogPosition(columns);

        CharSequence moves = findMediumMazeMoves(maze, frogPosition[0], frogPosition[1]);

        Actions actions = new Actions(driver);

        for (int i = 0; i < moves.length(); i++) {
            actions.sendKeys(String.valueOf(moves.charAt(i))).pause(Duration.ofSeconds(2));
        }

        Action mazeSolution = actions.build();
        mazeSolution.perform();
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

    private static List<Boolean> fillValidSpotsList(WebElement column) {
        List<Boolean> validSpots = new ArrayList<>();
        List<WebElement> divsInColumn = column.findElements(By.tagName("div"));

        for (WebElement div : divsInColumn) {
            boolean isValid = String.valueOf(div.getDomAttribute("style")).contains("green");

            validSpots.add(isValid);
        }

        return validSpots;
    }

    private static int[] findFrogPosition(List<WebElement> columns) {
        for (int columnIndex = 0; columnIndex < columns.size(); columnIndex++) {
            List<WebElement> cells = columns.get(columnIndex).findElements(By.tagName("div"));

            for (int rowIndex = 0; rowIndex < cells.size(); rowIndex++) {
                if (!cells.get(rowIndex).findElements(By.id("frog")).isEmpty()) {
                    return new int[]{columnIndex, rowIndex};
                }
            }
        }

        throw new RuntimeException("Frog not found in the maze.");
    }

    private static CharSequence findMediumMazeMoves(List<List<Boolean>> maze, int column, int row) {
        List<String> moveList = new ArrayList<>();
        StringBuilder moves = new StringBuilder();

        boolean[][] visited = new boolean[4][4];

        boolean foundPath = findPath(maze, visited, column, row, moveList);

        if (!foundPath) {
            throw new IllegalStateException("Could not find a valid path through the maze.");
        }

        moveList.add("w");

        for (String move : moveList) {
            moves.append(move);
        }

        return moves;
    }

    private static boolean findPath(List<List<Boolean>> maze, boolean[][] visited, int column, int row, List<String> moves) {
        if (row == 0) {
            return true;
        }

        visited[column][row] = true;

        int[][] directions = {
                {0, -1},
                {-1, 0},
                {1, 0},
                {0, 1}
        };

        String[] keys = {"w", "a", "d", "s"};

        for (int i = 0; i < directions.length; i++) {
            int nextColumn = column + directions[i][0];
            int nextRow = row + directions[i][1];

            if (isSafeMove(maze, visited, nextColumn, nextRow)) {
                moves.add(keys[i]);

                if (findPath(maze, visited, nextColumn, nextRow, moves)) {
                    return true;
                }

                moves.removeLast();
            }
        }

        return false;
    }

    private static boolean isSafeMove(List<List<Boolean>> maze, boolean[][] visited, int column, int row) {
        return column >= 0 && column < maze.size() && row >= 0 && row < maze.get(column).size() && maze.get(column).get(row) && !visited[column][row];
    }
}
