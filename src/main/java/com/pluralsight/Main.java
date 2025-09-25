package com.pluralsight;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double firstNum = scanner.nextDouble();
        System.out.print("Enter the second number: ");
        double secondNum = scanner.nextDouble();
        System.out.println();
        System.out.println("Possible calculations");
        System.out.println("(A)dd");
        System.out.println("(S)ubtract");
        System.out.println("(M)ultiply");
        System.out.println("(D)ivide");
        System.out.print("Please select an option: ");
        scanner.nextLine();
        scanner.nextLine();
        System.out.println();
        double calculation = firstNum * secondNum;

        System.out.printf("%f * %f = %f", firstNum, secondNum, calculation);



    }
}
