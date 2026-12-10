package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.MainPage;

import static org.junit.Assert.assertEquals;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Switching to the 'Булки' tab")
    @Description("Clicking on the 'Булки' tab makes it active in the builder")

    public void testSwitchingBunsTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.openPage();
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertEquals("Булки", mainPage.getActiveDesignerTab());
    }

    @Test
    @DisplayName("Switching to the 'Соусы' tab")
    @Description("Clicking on the 'Соусы' tab makes it active in the builder")

    public void testSwitchingSaucesTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.openPage();
        mainPage.clickSaucesTab();

        assertEquals("Соусы", mainPage.getActiveDesignerTab());
    }

    @Test
    @DisplayName("Switching to the 'Начинки' tab")
    @Description("Clicking on the 'Начинки' tab makes it active in the builder")

    public void testSwitchingFillingsTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.openPage();
        mainPage.clickFillingsTab();

        assertEquals("Начинки", mainPage.getActiveDesignerTab());
    }
}
