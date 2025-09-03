package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class dependOnTest {

     @Test
    public void oLevel(){
        System.out.println("oLevel");
    }

    @Test(dependsOnMethods = "oLevel")
    public void aLevel(){
        System.out.println("a level");

    }
    @Test(dependsOnMethods = {"oLevel", "aLevel"},alwaysRun = true)
    public void campus(){
        System.out.println("campus");
    }
}
