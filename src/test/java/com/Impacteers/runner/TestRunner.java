package com.Impacteers.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(plugin = { "pretty",
"json:target\\report.json" },name ="Verify Job Functionalities", glue = "com.Impacteers.stepdefinition", features = "src\\main\\resources")

public class TestRunner {

}
