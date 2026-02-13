package org.example;

import java.util.function.Predicate;

public class Main3 {
    public static void main(String[] args) {
        Predicate<String> predicate=(String s)->s.length()>5;
        Boolean res=predicate.test("Ajay");
        System.out.println("Result:"+res);
    }
}
