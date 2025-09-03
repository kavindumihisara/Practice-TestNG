package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class testng_1 {

    @Test(priority = 0)
    public void login(){
        System.out.println("login");
    }
    @Test(priority = 1)
    public void cteate(){
        System.out.println("create");
        Assert.assertEquals(1,1);
    }
    @Test(priority = 2,enabled = false)
    public void edit(){
        System.out.println("edit");
    }
    @Test(priority = 3)
    public void delet(){
        System.out.println("delet");
    }
    @Test(priority = 4)
    public void logout(){
        System.out.println("logout");
    }
}
