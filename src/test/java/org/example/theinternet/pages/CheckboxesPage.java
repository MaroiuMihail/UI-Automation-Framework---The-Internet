package org.example.theinternet.pages;

import org.example.theinternet.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CheckboxesPage extends BasePage {

    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "#checkboxes input[type='checkbox']")
    private List<WebElement> checkboxes;

    public int getCheckboxCount() {
        return checkboxes.size();
    }

    public boolean isCheckboxSelected(int index) {
        return checkboxes.get(index).isSelected();
    }

    public void clickCheckbox(int index) {
        click(checkboxes.get(index));
    }

    public void selectCheckbox(int index) {
        if (!isCheckboxSelected(index)) {
            clickCheckbox(index);
        }
    }

    public void unselectCheckbox(int index) {
        if (isCheckboxSelected(index)) {
            clickCheckbox(index);
        }
    }
}
