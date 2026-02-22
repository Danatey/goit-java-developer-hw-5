package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("FibonacciIterative: " + FibonacciIterative.find(7));
        System.out.println("FibonacciRecursive: " + FibonacciRecursive.find(7));
        System.out.println("FibonacciDynamic: " + FibonacciDynamic.find(7));

    }
}