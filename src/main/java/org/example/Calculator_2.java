package org.example;

import java.util.Scanner;

public class Calculator_2 {
    public static void main(String[] args) {
        Scanner info = new Scanner(System.in);
        System.out.println("What is your initial deposit?");
        double p = info.nextDouble();

        System.out.println("What is your annual interest rate?");
        double air = info.nextDouble();
        double r = air / 100;

        System.out.println("How many years of interest?");
        double years = info.nextDouble();
        double t = years * 365;

        double fv = p *( Math.pow(1 +(r / 365),t));
        double tI = fv - p;

        System.out.println("If you deposit " + p + " in a CD that earns " + air + " interest and mature in " + years +
                " years, your CD's ending balance will be "
        + fv + " and you would've earned " + tI + " in interest.");



    }
}
