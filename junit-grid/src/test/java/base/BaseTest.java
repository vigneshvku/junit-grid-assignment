package base;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class BaseTest {

    protected WebDriver driver;

    public void setup(String browser, String platform) throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setBrowserName(browser);
        caps.setCapability("browserVersion", "latest");

        HashMap<String, Object> ltOptions = new HashMap<>();

        ltOptions.put("platformName", platform);
        ltOptions.put("build", "JUnit Grid Assignment");
        ltOptions.put("name", browser + " Test");

        // 👉 Replace with your credentials
        ltOptions.put("user", "vigneshvpersistent");
        ltOptions.put("accessKey", "LT_9rGw8BqHxVdxLOho7pYpOd1hjWVGlO1bs2lNZBAf7PsidXy");

        ltOptions.put("video", true);
        ltOptions.put("network", true);
        ltOptions.put("console", true);
        ltOptions.put("visual", true);

        caps.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(
                new URL("https://hub.lambdatest.com/wd/hub"),
                caps);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.testmuai.com/selenium-playground/");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
