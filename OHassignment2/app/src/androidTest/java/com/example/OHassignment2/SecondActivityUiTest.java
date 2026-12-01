package com.example.OHassignment2;

import static org.junit.Assert.assertNotNull;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.uiautomator.By;
import androidx.test.uiautomator.UiDevice;
import androidx.test.uiautomator.UiObject2;
import androidx.test.uiautomator.Until;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class SecondActivityUiTest {

    private static final String APP_PACKAGE = "com.example.cs412androidapp";
    private static final String APP_LABEL = "CS412AndroidApp";
    private static final long TIMEOUT = 5000;

    private UiDevice device;

    @Before
    public void setUp() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation());
        device.pressHome();
        String launcher = device.getLauncherPackageName();
        assertNotNull("Launcher package not found", launcher);
        device.wait(Until.hasObject(By.pkg(launcher).depth(0)), TIMEOUT);
    }

    @Test
    public void explicitButtonShowsChallenges() {

        int w = device.getDisplayWidth();
        int h = device.getDisplayHeight();
        device.swipe(w / 2, (int) (h * 0.8), w / 2, h / 5, 30);

        UiObject2 icon = device.wait(Until.findObject(By.text(APP_LABEL)), TIMEOUT);
        assertNotNull("Launcher icon not found: " + APP_LABEL, icon);
        icon.click();
        device.wait(Until.hasObject(By.pkg(APP_PACKAGE).depth(0)), TIMEOUT);

        UiObject2 button = device.wait(Until.findObject(By.text("Start Activity Explicitly")), TIMEOUT);
        assertNotNull("Start Activity Explicitly button not found", button);
        button.click();

        device.waitForIdle();
        UiObject2 challenge = device.wait(Until.findObject(By.textContains("Supporting different screen sizes")), 10000);
        if (challenge == null) {
            StringBuilder seen = new StringBuilder();
            for (UiObject2 o : device.findObjects(By.pkg(APP_PACKAGE))) {
                seen.append("[").append(o.getText()).append("] ");
            }
            org.junit.Assert.fail("Challenge not found. Visible text in app: " + seen);
        }
    }
}