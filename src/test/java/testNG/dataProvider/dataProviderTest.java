package testNG.dataProvider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderTest {

    @Test(dataProvider = "getData" , dataProviderClass = custumDataProvider.class)
    public void logindata(String name, String password) {
        System.out.println(name + password);

    }



}