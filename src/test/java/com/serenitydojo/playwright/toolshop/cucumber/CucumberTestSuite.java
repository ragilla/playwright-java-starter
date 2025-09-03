package com.serenitydojo.playwright.toolshop.cucumber;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/catalog")
@ConfigurationParameter(
        key = "cucumber.plugin",
        value = "pretty," +
                "html:target/cucumber-reports/cucumber.html"

)
public class CucumberTestSuite {


}
