package org.example.theinternet.tests;

import org.example.theinternet.base.BaseTest;
import org.example.theinternet.pages.CheckboxesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckboxesTest extends BaseTest {

    @Test
    public void checkboxes_canBeSelectedAndUnselected() {
        getDriver().get(BASE_URL + "/checkboxes");

        CheckboxesPage checkboxesPage = new CheckboxesPage(getDriver());

        Assert.assertEquals(
                checkboxesPage.getCheckboxCount(),
                2,
                "There should be exactly 2 checkboxes."
        );

        checkboxesPage.selectCheckbox(0);
        Assert.assertTrue(
                checkboxesPage.isCheckboxSelected(0),
                "Checkbox 0 should be selected."
        );

        checkboxesPage.unselectCheckbox(1);
        Assert.assertFalse(
                checkboxesPage.isCheckboxSelected(1),
                "Checkbox 1 should be unselected."
        );
    }
}
