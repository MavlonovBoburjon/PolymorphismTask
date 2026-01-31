package org.example;

public class Main {
    public static void main(String[] args) {

        MathFunction math = new MathFunction();

        System.out.println("ADD:");
        System.out.println(math.add(5, 3));
        System.out.println(math.add(2.5, 1.5));

        System.out.println("\nSUB:");
        System.out.println(math.sub(10, 4));
        System.out.println(math.sub(5.5, 2.2));

        System.out.println("\nMULTIPLY:");
        System.out.println(math.multiply(4, 6));
        System.out.println(math.multiply(2.5, 3));

        System.out.println("\nDIV:");
        System.out.println(math.div(20, 4));
        System.out.println(math.div(7.5, 2.5));

        System.out.println("\nABS:");
        System.out.println(math.abs(-10));
        System.out.println(math.abs(-7.8));

        System.out.println("\nPOW:");
        System.out.println(math.pow(5));
        System.out.println(math.pow(3.2));
    }
}

