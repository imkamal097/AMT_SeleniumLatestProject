package RunnerPack;
 
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(features = {"src/test/java/Features/f1Login.feature"},
glue= "Stepdef",
plugin = {"pretty","html:target/htmlreports/report.html"}
)
public class StepRunner extends AbstractTestNGCucumberTests{

}
 