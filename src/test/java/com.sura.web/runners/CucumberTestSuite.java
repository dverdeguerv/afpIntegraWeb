package com.sura.web.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = {"src/test/resources/features"},
        glue = {"com.sura.web.stepdefinitions"},
        plugin = {"pretty", "json:target/cucumber-reports/cucumber.json"},
        tags = "@ESCENARIO_RETIRO_NO_APLICABLE",
        snippets = CucumberOptions.SnippetType.CAMELCASE)

public class CucumberTestSuite {

}


