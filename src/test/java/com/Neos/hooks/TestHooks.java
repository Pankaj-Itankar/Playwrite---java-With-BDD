package com.Neos.hooks;

import com.aventstack.extentreports.Status;
import com.Neos.base.BaseTest;
import io.cucumber.java.*;

public class TestHooks extends BaseTest {

    @Before
    public void beforeScenario(Scenario scenario) throws Exception {
        startPlaywrightSession(scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        Status status = scenario.isFailed() ? Status.FAIL : Status.PASS;
        Throwable failure = scenario.isFailed()
                ? new RuntimeException("Scenario failed: " + scenario.getName())
                : null;
        stopPlaywrightSession(status, failure);
    }
}
