package org.example;

import java.util.Scanner;
import java.util.function.BinaryOperator;

public class FunctionalAssignment2 {
    public static void main(String[] args) {
        BinaryOperator<Integer> add = (a,b) ->a+b;
        BinaryOperator<Integer> sub = (a, b) -> a-b;
        BinaryOperator<Integer> multiply = (a, b) -> a*b;
        BinaryOperator<Integer> divide = (a,b) -> a/b;
        BinaryOperator<Integer> power = (a, b) -> (int) Math.pow(a,b);
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        
        while (true) {
            System.out.println("\n1. Add\n2. Subtract\n3. Multiply\n4. Divide\n5. Power\n6. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.println(add.apply(num1, num2));
                    break;
                case 2:
                    System.out.println(sub.apply(num1, num2));
                    break;
                case 3:
                    System.out.println(multiply.apply(num1, num2));
                    break;
                case 4:
                    System.out.println(divide.apply(num1,num2));
                    break;
                case 5:
                    System.out.println(power.apply(num1, num2));
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
