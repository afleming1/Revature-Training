package com.revature.inFormed.pom;

import com.revature.inFormed.utils.Alerts;
import com.revature.inFormed.utils.ResourceLoader;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class LevelTwoPOM extends BasePOM {
    private static final String URL = ResourceLoader.getResource("public/inFormed/Level-2.html").toString();

    @FindBy(name = "input1")
    public WebElement dropdownElement;

    @FindBy(css = "fieldset input[type='checkbox']")
    public List<WebElement> checkboxElements;

    @FindBy(css = "fieldset input[type='radio']")
    public List<WebElement> radioButtonElements;

    @FindBy(name = "dateInput")
    public WebElement calendarDateElement;

    @FindBy(css = "button")
    public List<WebElement> buttonElements;

    public LevelTwoPOM(WebDriver driver) {
        super(driver, URL);
    }

    public void selectDropdownOption() {
        String dropdownValue = getDefinitionValue("Dropdown");

        Select dropdown = new Select(dropdownElement);
        dropdown.selectByVisibleText(dropdownValue);
    }

    public void checkAllCheckbox() {
        String checkboxValue = getDefinitionValue("Checkbox");

        if (checkboxValue.equalsIgnoreCase("All of them")) {
            for (WebElement checkbox : checkboxElements) {
                if (!checkbox.isSelected()) {
                    checkbox.click();
                }
            }
        }
    }

    public void markRadioButton() {
        String buttonValue = getDefinitionValue("Button to submit");
        String radioValue = buttonValue.equals("3") ? "3" : "2";

        for (WebElement radioButton : radioButtonElements) {
            if (radioButton.getAttribute("value").equals(radioValue)) {
                if (!radioButton.isSelected()) {
                    radioButton.click();
                }

                return;
            }
        }
    }

    public void checkCalendarDate() {
        String dateValue = getDefinitionValue("Date");

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];",
                calendarDateElement,
                dateValue
        );
    }

    public void clickSubmitButton() {
        String buttonValue = getDefinitionValue("Button to submit");

        for (WebElement button : buttonElements) {
            if (button.getText().trim().equals(buttonValue)) {
                button.click();
                System.out.println("Level Two Alert Status: " + Alerts.getAlertText(driver));
                return;
            }
        }
    }
}
