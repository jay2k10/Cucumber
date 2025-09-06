package com.gss.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/com/gss/feature/Registration.feature",
        glue = "com.gss.step",
        plugin = "pretty"
)

public class UserRegistrationRunner {
}
