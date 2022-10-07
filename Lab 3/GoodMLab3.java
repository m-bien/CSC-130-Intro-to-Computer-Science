package GoodMLab3;

import java.util.Scanner;
/**
 * My words and actions will reflect Academic Integrity.
 * I will not cheat or lie or steal in academic matters.
 * I will promote integrity in the UNCG community.
 * Madelyn Good     9/14/2021
 */

// Lab Three

/*
   Madelyn Good 
   CSC 130-01
**/

public class GoodMLab3 {
    public static void main(String[] args) {
        System.out.println("Lab Three");
        System.out.println("Madelyn Good");
        System.out.println("CSC 130-01");
        System.out.println();
        System.out.println("This program will ask a user to enter 3 numbers in the range of 0 to 15.");
        System.out.println("The user will then be shown a menu that has 4 choices.");
        System.out.println("Choice 1 will add the three numbers together");
        System.out.println("Choice 2 will compare and sort the numbers");
        System.out.println("Choice 3 will generate 4 random numbers to create a 4-digit PIN");
        System.out.println("Choice 4 will test if numbers are above 2, 4, & 6 respectively");
        
        // --- variables ---
        int choice = 0;
        int numberOne = 0;
        int numberTwo = 0;
        int numberThree = 0;
        int randomNumber1 = 0;
        int randomNumber2 = 0;
        int randomNumber3 = 0;
        int randomNumber4 = 0;
        int temp = 0;
        int sum = 0;
        boolean testing = true;
        
        // --- input 3 numbers ---
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("\nEnter a whole number in the range of 0 to 15: ");
        numberOne = keyboard.nextInt();

        System.out.print("Enter another whole number in the range of 0 to 15: ");
        numberTwo = keyboard.nextInt();

        System.out.print("Enter a third whole number in the range of 0 to 15: ");
        numberThree = keyboard.nextInt();
        
        // --- menu ---
        System.out.println();
        System.out.println("\n************************* Menu *************************");
        System.out.println("1. Add the three numbers together");
        System.out.println("2. Compare and sort the numbers");
        System.out.println("3. Use generated random numbers to create a 4-digit PIN");
        System.out.println("4. Test if numbers are above 2, 4, & 6");
        System.out.println("********************************************************\n");

        System.out.print("Enter your menu choice, 1, 2, 3, or 4: ");
        choice = keyboard.nextInt();

        // --- switch --- 
        switch (choice) {
            case 1:
                sum = numberOne + numberTwo + numberThree;
                System.out.println("The sum is of " + numberOne + " + " + numberTwo + " + " + numberThree + " = " + sum); 
                break;

            case 2:
                if (numberTwo < numberOne) {
                    temp = numberOne;
                    numberOne = numberTwo;
                    numberTwo = temp;
                }
                if (numberThree < numberTwo) {
                    temp = numberTwo;
                    numberTwo = numberThree;
                    numberThree = temp;
                }
                if (numberTwo < numberOne) {
                    temp = numberOne;
                    numberOne = numberTwo;
                    numberTwo = temp;
                }
                System.out.println("In sorted order the numbers are: " + numberOne + " " + numberTwo + " " + numberThree);
                break;

            case 3:
                System.out.println("\nGenerating a 4-digit pin number. Numbers can be duplicated");
                randomNumber1 = (int)(Math.random() * 10);
                randomNumber2 = (int)(Math.random() * 10);
                randomNumber3 = (int)(Math.random() * 10);
                randomNumber4 = (int)(Math.random() * 10);
                System.out.println("   Your pin number is: " + randomNumber1 + randomNumber2 + randomNumber3 + randomNumber4 + "\n");
                break;

            case 4:
                testing = numberOne > 2 && numberTwo > 4 && numberThree > 6;

                if (testing) {
                    System.out.println("\nThe numbers are above 2, 4, & 6.");
                } else {
                    System.out.println("\nThe numbers are not above 2, 4, & 6.");
                }
                break;
        }
    }
}
