package Chapter6;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/28/2025
 * DataDrivenTests:
 */
public class DataDrivenTests {


    @Test(dataProvider = "testScores")
    public void testPassStudents(int test1, int test2, int test3){
        System.out.println("test1 = " + test1 + ", test2 = " + test2 + ", test3 = " + test3);

        assertTrue(test1 >= 50 || test2 >= 50 || test3 >= 50);

    }

    @Test(dataProvider = "loanData")
    public void testLoanApproval(String firstname, String lastname, double salary, int age, boolean isMarried){
        System.out.println("firstname = " + firstname + ", lastname = " + lastname + ", salary = " + salary +
                ", age = " + age + ", isMarried = " + isMarried);

        assertTrue(salary >= 13000.00 && isMarried, firstname + " " + lastname + " cannot be approved for a loan at this moment");
    }


    @DataProvider
    public Object[][] testScores(){
        return new Object[][]{
                {75, 45, 36},
                {65, 33, 47}
        };
    }

    @DataProvider(name = "loanData")
    public Object[][] personData(){
        return new Object[][]{
                {"Tom", "Smith", 10000.00, 27, true},
                {"Jessica", "Jones", 15000.00, 25, true},
                {"Carol", "Michaels", 25000.00, 23, false}
        };
    }

}
