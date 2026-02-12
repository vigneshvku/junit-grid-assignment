package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SeleniumPlaygroundTests extends BaseTest {


// =====================================================
// Scenario 1 – Radio Button Demo
// =====================================================
@Test
public void testRadioButtonScenario() throws Exception {

    setup("Chrome", "Windows 10");

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(20));

    wait.until(ExpectedConditions
            .elementToBeClickable(
                    By.linkText("Radio Buttons Demo")))
            .click();

    wait.until(ExpectedConditions
            .elementToBeClickable(
                    By.xpath("//input[@value='Female']")))
            .click();

    driver.findElement(By.id("buttoncheck")).click();

    String msg = wait.until(ExpectedConditions
            .visibilityOfElementLocated(
                    By.className("radiobutton")))
            .getText();

    assertTrue(msg.contains("Female"));

    tearDown();
}

// =====================================================
// Scenario 2 – Window Popup Modal
// =====================================================
@Test
public void testWindowPopupScenario() throws Exception {

setup("Chrome", "Windows 10");

WebDriverWait wait =
        new WebDriverWait(driver, Duration.ofSeconds(40));

// Click Window Popup Modal
wait.until(ExpectedConditions
        .elementToBeClickable(
                By.linkText("Window Popup Modal")))
        .click();

String parentWindow =
        driver.getWindowHandle();

// Click Follow On Twitter
wait.until(ExpectedConditions
        .elementToBeClickable(
                By.linkText("Follow On Twitter")))
        .click();

// Wait new window open
wait.until(driver ->
        driver.getWindowHandles().size() > 1);

Set<String> windows =
        driver.getWindowHandles();

// Switch to new window
for (String win : windows) {
    if (!win.equals(parentWindow)) {
        driver.switchTo().window(win);
    }
}

// Validate window opened
assertTrue(driver.getWindowHandles().size() > 1);

tearDown();

}
//========================================= // Cross Browser Execution Tests // ========================================= 
@Test
public void chromeTest() throws Exception { 
	setup("Chrome", "Windows 10"); 
tearDown(); 
}
@Test
public void firefoxTest() throws Exception
{ 
	setup("Firefox", "Windows 11"); 
	tearDown(); 
}
@Test 
public void edgeTest() throws Exception { 
	setup("MicrosoftEdge", "Windows 10"); 
	tearDown(); 
	} 
@Test public void safariTest() throws Exception 
{ 
	setup("Safari", "macOS Ventura"); 
	tearDown(); 
	}

}
