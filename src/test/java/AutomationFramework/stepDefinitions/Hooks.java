package AutomationFramework.stepDefinitions;

import java.io.IOException;

import AutomationFramework.TestComponents.BaseTest;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks extends BaseTest {

    @Before
    public void setup() throws IOException {
        launchApplication();   // ✅ CORRECT PLACE
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
