package testNG.dataProvider;

import org.testng.annotations.DataProvider;

public class custumDataProvider{

@DataProvider
public Object[][] getData () {
        Object[][] Data = {{"abc@gmail.com", "abc123"}, {"abs@gmail.com", "abc123"}, {"abp@gmail.com", "abc13"}};
        return Data;
        }
}
