package org.example;

public class FibonacciRecursive {
    public static long find(int n) {
        if (n <= 1) {
            return n;
        }

        return find(n - 1) + find(n - 2);
    }
}
