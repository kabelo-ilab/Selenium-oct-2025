package Chapter6;

import org.testng.annotations.*;

import static org.testng.Assert.*;

public class CalculatorTest {

    Calculator objCalc;
    @BeforeClass
    public void setup(){
        objCalc = new Calculator(7,5);
    }

    @Test(testName = "TC1 - Initialize", description = "Initialize array values", priority = 4)
    public void init(){
        objCalc.setNumbers(1,2,3,4);
    }
    @Test(testName = "TC2 - Test Sum", description = "Test the sum of two numbers", groups = {"arithmetic"})
    public void testSum() {
        //Arrange - expected results / output
        double expected = 12;
        //Actual - let the system do the actual processing
        double actual = objCalc.sum();
        //Assert - compare expected results with actual results

        System.out.println("The sum of " + objCalc.getNum1() + " and " + objCalc.getNum2() + " = " + expected);
        assertEquals(actual, expected);
    }

    @Test(testName = "TC3 - Difference", description = "The the difference of two numbers", groups = {"arithmetic"})
    public void testDifference() {
        double expected = 2;
        double actual = objCalc.difference();
        assertEquals(actual, expected);
    }

    @Test(testName = "TC4 - Product", description = "Test the product of two numbers", groups = {"arithmetic"})
    public void testProduct() {
        assertEquals(objCalc.product(), 35.0);
    }

    @Test(testName = "TC5 - Quotient", description = "Calculate the quotient of two numbers", groups = {"arithmetic"})
    public void testQuotient() {
        assertEquals(objCalc.quotient(), 1.4);
    }

    @Test(testName = "TC6 - Factorial", description = "Find the factorial of a number", dependsOnGroups = {"arithmetic"})
    public void testFactorial() {
        long expected = 24;
        long actual = objCalc.factorial(4);
        assertEquals(actual, expected);
    }

    @Test(testName = "TC7 - Get Total", priority = 1, dependsOnMethods = {"init"})
    public void testGetTotal() {
        //1,2,3,4
        System.out.println("Total: " + objCalc.getTotal());
        assertEquals(objCalc.getTotal(),10);

    }

    @Test(testName = "TC8 - Get Average", priority = 1, dependsOnMethods = {"init", "testGetTotal"})
    public void testGetAverage() {
        assertTrue(objCalc.getAverage() == 2.5);
    }

    @Test(testName = "TC9 - Divide by zero", expectedExceptions = ArithmeticException.class)
    public void  testDivideWithZero(){
        objCalc = new Calculator(7,0);
    }

    @AfterClass
    public void tearDown(){
        objCalc = null;
    }
}