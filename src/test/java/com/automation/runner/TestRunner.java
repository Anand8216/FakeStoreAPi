package com.automation.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.automation.stepDefinitions",
        plugin = {"pretty"}
)
public class TestRunner extends AbstractTestNGCucumberTests {
}