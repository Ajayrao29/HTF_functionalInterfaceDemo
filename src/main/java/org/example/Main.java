package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Greeting gm=()-> System.out.println("Good morning !!");
        gm.greet();

        Calculator c=new Calculator();
        c.compute(22,33,(int a,int b)->a*b);
    }
}

