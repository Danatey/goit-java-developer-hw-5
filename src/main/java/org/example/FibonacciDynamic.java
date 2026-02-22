package org.example;

import java.util.HashMap;
import java.util.Map;

public class FibonacciDynamic {
    private static final Map<Integer, Long> cache = new HashMap<>();

    public static long find(int n) {
        if (n <= 1) {
            return n;
        }

        if (cache.containsKey(n)) {
            return cache.get(n);
        }

        long result = find(n - 1) + find(n - 2);
        cache.put(n, result);

        return result;
    }
}
