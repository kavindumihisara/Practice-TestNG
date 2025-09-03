package testNG;

import org.testng.annotations.Test;

public class groupTest {

    @Test(groups = {"s","r"})
    public void test_01(){
        System.out.println("this is smoke and regression test case");
    }
    @Test(groups = {"r"})
    public void test_02(){
        System.out.println("this is regression test case");
    }
    @Test
    public void test_03(){
        System.out.println("this is not regression test case");
    }
    @Test(groups = {"s"})
    public void test_04(){
        System.out.println("this is smoke test case");
    }
    @Test(groups = {"s","r"})
    public void test_05(){
        System.out.println("this is smoke and regression test case");
    }

}
