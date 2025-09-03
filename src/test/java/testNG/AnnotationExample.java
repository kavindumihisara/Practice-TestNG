package testNG;

import org.testng.annotations.*;

import java.sql.SQLOutput;

public class AnnotationExample {
    @Test
    public void test01() {
        System.out.println("test 01");
    }
    @Test
    public void test02() {
        System.out.println("test 02");


    }

    @BeforeMethod
    public void BeforeMethod() {
        System.out.println("BeforeMethod");

    }

    @AfterMethod
    public void AfterMethod () {
        System.out.println("AfterMethod");

    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("beforeClass");

    }

    @AfterClass
    public void afterClass() {
        System.out.println("afterClass");

    }
    @BeforeTest
    public void BeforeTest() {
        System.out.println("BeforeTest");
    }
    @AfterTest
    public void AfterTest(){
        System.out.println("AfterTest");
    }
    @BeforeSuite
    public void BeforeSuite(){
        System.out.println("BeforeSuite");
    }
    @AfterSuite
    public void AfterSuite(){
        System.out.println("AfterSuite");

    }


}
