package testNG.listners;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(custumListners.class)
public class listnersTest {

    @Test
    public void test01(){
        System.out.println("i am inside method 1");
    }
    @Test
    public void test02(){
        System.out.println("i am inside method 2");
        Assert.assertTrue(false);
    }
    @Test(timeOut = 1000)
    public void test03() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("i am inside method 3");
    }
    @Test(dependsOnMethods = "test03")
    public void test04(){
        System.out.println("i am inside method 4");
    }

}
