package org.example;

public class Consumer {
    public static void main(String[] args) {
        java.util.function.Consumer<String> consumer=(String s)->System.out.println(s);
        consumer.accept("Virat Kohli");
    }
}




