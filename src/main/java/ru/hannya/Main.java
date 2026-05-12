package ru.hannya;

public class Main {
    private static int factorial(int n) {
        int result = 1;
        if (n == 1 || n == 0) {
            return result;
        }
        result = n * factorial(n - 1);
        return result;
    }

    public static void main(String[] args) {
        int a = factorial(9);
        System.out.println(a);
    }
}