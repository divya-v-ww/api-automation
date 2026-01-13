package apiautomation.apiutils;

import org.testng.annotations.DataProvider;

public class DataproviderUtil {

    @DataProvider
    public Object[][] userData() {
        return new Object[][] {
            {"Smith", "QA"},
            {"Sam", "Automation"}
        };
    }
}
