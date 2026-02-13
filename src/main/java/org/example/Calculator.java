package org.example;

public class Calculator {
    public void compute(int a,int b,MathOperation op){
        int result=op.operate(a,b);
        System.out.println(result);
    }
}
