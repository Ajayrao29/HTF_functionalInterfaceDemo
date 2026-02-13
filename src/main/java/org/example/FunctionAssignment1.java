package org.example;

import java.util.Scanner;
import java.util.function.UnaryOperator;

public class FunctionAssignment1 {
    public static void main(String[] args) {
        UnaryOperator<String> shout = s -> s.toUpperCase() + " !!!";
        UnaryOperator<String> sleep = s -> s.toLowerCase() + " :(";
        UnaryOperator<String> reverse = s -> new StringBuilder(s).reverse().toString();
        
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER DATA: ");
        String input = sc.nextLine();
        
        while (true) {
            System.out.println("\n1. Shout\n2. Sleep\n3. Reverse\n4. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.println(shout.apply(input));
                    break;
                case 2:
                    System.out.println(sleep.apply(input));
                    break;
                case 3:
                    System.out.println(reverse.apply(input));
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
