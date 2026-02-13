package org.example;

import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.function.BinaryOperator;

public class Functiondemo {
    public static void main(String[] args) {
        Function<String, Integer> function=(String s)->s.length();
        Integer result=function.apply("MS Dhoni)");
        System.out.println("Result:"+result);

        UnaryOperator<String> toUpper=s->s.toUpperCase();
        System.out.println("Upper:"+toUpper.apply("hello"));

        BinaryOperator<Integer> binary=Integer::sum;
        System.out.println("Binary:"+binary.apply(10,20));
    }
}


