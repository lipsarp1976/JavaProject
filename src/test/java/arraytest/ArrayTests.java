package arraytest;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.testng.annotations.Test;

public class ArrayTests {
	List<String> list = new ArrayList<String>();
    @Test(groups="Sanity")
    public void arrayListAddFunction() {	
    	 list.add("Banana");
    	 list.add("Mango");
    	 list.add("Papaya");
    	 list.add("Guava");
    	 System.out.println("list of element added"+list);
    	 List<String> expectedlist = List.of("Banana","Mango","Papaya","Guava");
    	 assert list.containsAll(expectedlist);
    }

    @Test(dependsOnMethods= {"arrayListAddFunction"},dependsOnGroups={"Sanity"})
    public void arrayListRemoveSpecificElement()
    {
    	list.remove(0);
    	System.out.println("removed element"+list);
    	List<String> expectedlist = List.of("Mango","Papaya","Guava");
    	assert list.containsAll(expectedlist);
    }
    
    @Test(groups="Sanity",invocationCount=3)
    public void arrayListRemoveSpecificElementByValue()
    {
    	list.remove("Papaya");
    	System.out.println("removed element"+list);
    	List<String> expectedlist = List.of("Mango","Guava");
    	assert list.containsAll(expectedlist);
    }
    
    @BeforeSuite
    public void beforeSuite() { System.out.println("Before Suite"); }

    @AfterSuite
    public void afterSuite() { System.out.println("After Suite"); }

    @BeforeTest
    public void beforeTest() { System.out.println("Before Test"); }

    @AfterTest
    public void afterTest() { System.out.println("After Test"); }

    @BeforeClass
    public void beforeClass() { System.out.println("Before Class"); }

    @AfterClass
    public void afterClass() { System.out.println("After Class"); }

    @BeforeMethod
    public void beforeMethod() { System.out.println("Before Method"); }

    @AfterMethod
    public void afterMethod() { System.out.println("After Method"); }
    
    @BeforeGroups
    public void beforeGroup() { System.out.println("Before Group"); }

    @AfterGroups
    public void afterGroup() { System.out.println("After Group"); }

    @Test(priority = 1, groups = {"smoke"})
    public void test1() { System.out.println("Executing Test 1"); }

    @Test(priority = 2, dependsOnMethods = {"test1"})
    public void test2() { System.out.println("Executing Test 2"); }

    @Test(enabled = false)
    public void skippedTest() { System.out.println("This won't run"); }
}
