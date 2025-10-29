package Chapter6;

import java.text.DecimalFormat;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/28/2025
 * Calculator:
 */
public class Calculator {
        private int num1, num2;
        private int[] numbers;
        DecimalFormat df = new DecimalFormat("#.##");

        public Calculator(int num1, int num2) {
            setNum1(num1);
            setNum2(num2);
        }

        public int getNum1() {
            return num1;
        }

        public void setNum1(int num1) {
            this.num1 = num1;
        }

        public int getNum2() {
            return num2;
        }

        public void setNum2(int num2) {
            this.num2 = num2;
        }

        public int[] getNumbers() {
            return numbers;
        }

        public void setNumbers(int... numbers) {
            this.numbers = numbers;
        }

        public double sum(){
            return num1 + num2;
        }
        public double difference(){
            return num1 - num2;
        }
        public double product(){
            return num1 * num2;
        }
        public double quotient(){
            if (num2 == 0) throw new ArithmeticException("Cannot divide by zero");
            return num1 / num2;
        }
        public long factorial(int number) {
            long factorial = 1;
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }
            return factorial;
        }

        public double getTotal(){
            double total = 0;

            for (int num : numbers){
                total += num;
            }

            return total;
        }

        public double getAverage(){
            double total = 0, count = 0;

            for (int num : numbers){
                total += num;
                count++;
            }

            return (total / count);
        }

        public int exponent(int number, int power){
            return (int) Math.pow(number,power);
        }

        public double calculateBMI(double height, double weight){

            return Double.parseDouble(df.format(weight / (Math.pow(height,2))));

        }
}
