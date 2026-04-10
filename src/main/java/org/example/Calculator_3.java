package org.example;

import java.util.Scanner;

public class Calculator_3 {
    public static void main(String[] args) {
        Scanner info = new Scanner(System.in);
        System.out.println("What is your desired monthly payment?");
        double pMT = info.nextDouble();

        System.out.println("What is your annual interest rate?");
        double air = info.nextDouble();
        double r = (air / 12) /100;

        System.out.println("How many years?");
        double years = info.nextDouble();
        double n = years * 12;
        double pv = pMT * (1 - Math.pow(1 + r, -n)) / r;
        System.out.println("To fund an annuity that pays " + pMT + " monthly for " + years + " years and earns an expected " +
                air + "% interest, you would need to invest $" + pv + " today.");








    }
}
