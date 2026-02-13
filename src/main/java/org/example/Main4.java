package org.example;

import java.util.function.Consumer;

public class Main4 {
    public static void main(String[] args) {
        Consumer<String> consumer=(String s)->System.out.println(s);
        consumer.accept("Virat Kohli");
    }
}




