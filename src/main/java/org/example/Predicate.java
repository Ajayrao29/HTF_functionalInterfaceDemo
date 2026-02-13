package org.example;

public class Predicate {
    public static void main(String[] args) {
        java.util.function.Predicate<String> predicate=(String s)->s.length()>5;
        Boolean res=predicate.test("Ajay");
        System.out.println("Result:"+res);
    }
}

