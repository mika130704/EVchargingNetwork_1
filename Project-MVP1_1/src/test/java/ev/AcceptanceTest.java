package ev;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "classpath:features", glue = "ev", plugin = {"summary", "json:target/cucumber.json"})
public class AcceptanceTest {
}
