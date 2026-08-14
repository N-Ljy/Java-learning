package Calculator;

import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        double result = 0;
        Calculator calc = new Calculator();
        Scanner sc=new Scanner(System.in);
        IO.println("Please enter your first number");
        double num1 = sc.nextDouble();
        IO.println("Please enter the operation you want to perform");
        String operation = sc.next();
        IO.println("Please enter your second number");
        double num2 = sc.nextDouble();
        switch(operation){
            case "+"-> result = calc.add(num1, num2);
            case "-"-> result = calc.subtract(num1,num2);
            case "*"-> result = calc.multiply(num1,num2);
            case "/"-> result = calc.divide(num1,num2);
            default -> IO.println("Invalid operation. Please try again.");
        }
        IO.println("The result is: " + result);
        sc.close();
    }
}
