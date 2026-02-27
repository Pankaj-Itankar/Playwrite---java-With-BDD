// java
package com.Neos.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
//        features = "src/test/resources/features",
        features = "src/test/resources/features/NeosConsent_submenu.feature",
        glue = {"com.Neos.steps", "com.Neos.hooks"},
        plugin = {"pretty", "html:target/cucumber-reports.html"},
//        we are commenting some code which will be created unnecessary creation with the help of @sanity tag
//        tags = "not @sanity",
        monochrome = true
)
public class FlexNeosRunner extends AbstractTestNGCucumberTests {
}
