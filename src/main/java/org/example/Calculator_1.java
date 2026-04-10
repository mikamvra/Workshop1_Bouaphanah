package org.example;

import java.util.Scanner;

public class Calculator_1 {
    public static void main(String[] args) {

        Scanner info = new Scanner(System.in);
        System.out.println("What is the amount for your loan?");
        double p = info.nextDouble();
        System.out.println("Your loan amount is " + p);

        System.out.println("How many years?");
        double years = info.nextDouble();
        double n = years * 12;
        System.out.println("What is your annual interest rate?");

        double air = info.nextDouble();
        double r = (air / 12) /100;
        System.out.println("Your monthly interest rate is " + r);

        double M = p *( r * Math.pow(1 + r, n) / (Math.pow(1 + r, n) - 1));
        double tI = (M * n) - p;

        System.out.println("Your monthly payment are " + M);
        System.out.println("Total interest: " + tI);


    }
}
