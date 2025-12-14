package com.lomovtsev.godel.esher.bach;

import java.util.HashMap;
import java.util.Map;

public class GTraverseFunction {
    public static void main(String[] args) {
//        new GFunction().print(64);
//        new GtFunction().print(64);
//        new FmFunction().print(64);
        new QFunction().print(256);
    }
    
    static class QFunction {

        final Map<Integer, Integer> cache = new HashMap<>();

        public void print(int n) {
            System.out.println("n\t|\tQ(n)\t");
            System.out.println("---------------");
            for (int i = 1; i <= n; i++) {
                var result = q(i);
                System.out.printf("%d\t|\t%d\t %n", i, result);

            }
        }
        
        int q(int n) {
            if (n == 1 || n == 2) {
                return 1;
            }
            if (cache.containsKey(n)) {
                return cache.get(n);
            }
            var result = q(n - q(n-1)) + q(n - q(n - 2));
            cache.put(n, result);
            return result;
        }
    }
    
    static class FmFunction {
        final Map<Integer, Integer> cacheF = new HashMap<>();
        final Map<Integer, Integer> cacheM = new HashMap<>();


        public void print(int n) {
            System.out.println("n\t|\tF(n)\t|\tM(n)");
            System.out.println("---------------");
            for (int i = 1; i <= n; i++) {
                var result = f(i);
                var mResult = m(i);
                System.out.printf("%d\t|\t%d\t|\t%d %n", i, result, mResult);

            }
        }

        public int f(int n) {
            if (n == 0) {
                return 1;
            }
            if (cacheF.containsKey(n)) {
                return cacheF.get(n);
            }
            var result = n - m(f(n-1));
            cacheF.put(n, result);
            return result;
        }
        
        public int m(int n) {
            if (n == 0) {
                return 0;
            }
            if (cacheM.containsKey(n)) {
                return cacheM.get(n);
            }
            var result = n - f(m(n -1));
            cacheM.put(n, result);
            return result;
        }
    }
    
    static class GFunction {
        final Map<Integer, Integer> cache = new HashMap<>();
        
        public void print(int n) {
            System.out.println("n\t|\tG(n)\t|\t∂(n)");
            System.out.println("---------------");
            int res = -1;
            int count = 0;
            for (int i = 1; i <= n; i++) {
                var result = g(i);
                if (result == res) {
                    count++;
                } else {
                    if (count == 0) {
                        System.out.println("================= ");
                    }
                    res = result;
                    count = 0;
                }
                System.out.printf("%d\t|\t%d\t|\t%d %n", i, result, delta(i));
                
            }
        }
        
        public int g(int n) {
            if (n == 0) {
                return 0;
            }
            if (cache.containsKey(n)) {
                return cache.get(n);
            }
            var result = n - g(g(n-1));
            cache.put(n, result);
            return result;
        }
        
        public int delta(int n) {
            return g(g(n-1));
        }
    }
    
    static class GtFunction {
        final Map<Integer, Integer> cache = new HashMap<>();
        
        public int gt(int n) {

            if (n == 0 || n < 0) {
                return 1;
            }
            if (n == 1 || n == 2) {
                return 1;
            }
            
            if (cache.containsKey(n)) {
                return cache.get(n);
            }
            var result = gt(n-1) + gt(gt(gt(n-1)));
            cache.put(n, result);
            return result;
        }

        public void print(int n) {
            System.out.println("n\t|\tG(n)\t|\t∂(n)");
            System.out.println("---------------");
            for (int i = 1; i <= n; i++) {
                System.out.printf("%d\t|\t%d\t|\t%d %n", i, gt(i), delta(i));
            }
        }

        public int delta(int n) {
            return n - gt(n);
        }
    }
}
